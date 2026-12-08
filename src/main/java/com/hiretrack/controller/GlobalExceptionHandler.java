package com.hiretrack.controller;

import com.hiretrack.dto.ErrorResponse;
import com.hiretrack.exception.ApplicationNotFoundException;
import com.hiretrack.exception.DuplicateApplicationException;
import com.hiretrack.exception.InvalidStatusTransitionException;
import com.hiretrack.exception.InvalidSalaryRangeException;
import com.hiretrack.exception.InvalidRangeException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.data.core.PropertyReferenceException;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler(ApplicationNotFoundException.class)
    public ResponseEntity<ErrorResponse> notfound(ApplicationNotFoundException ex, HttpServletRequest req){
        return build(HttpStatus.NOT_FOUND, ex.getMessage(), req, null);
    }

    @ExceptionHandler({DuplicateApplicationException.class, InvalidStatusTransitionException.class})
    public ResponseEntity<ErrorResponse> conflict(RuntimeException ex, HttpServletRequest req){
        return build(HttpStatus.CONFLICT, ex.getMessage(), req, null);
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex, HttpHeaders headers,
            HttpStatusCode status, WebRequest request) {
        Map<String, String> fields = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
        .forEach(e -> fields.putIfAbsent(e.getField(), e.getDefaultMessage()));
        String path = ((ServletWebRequest) request).getRequest().getRequestURI();
        return ResponseEntity.badRequest().body(new ErrorResponse(
            Instant.now(), 400, "Bad Request", "Validation failed", path, fields));
    }

    @Override
    protected ResponseEntity<Object> handleExceptionInternal(Exception ex, Object body,
            HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        HttpStatus s = HttpStatus.valueOf(status.value());
        String path = ((ServletWebRequest) request).getRequest().getRequestURI();
        return ResponseEntity.status(s).headers(headers).body(new ErrorResponse(
            Instant.now(), s.value(), s.getReasonPhrase(), ex.getMessage(), path, null));
    }

    @ExceptionHandler({InvalidSalaryRangeException.class, PropertyReferenceException.class, InvalidRangeException.class})
    public ResponseEntity<ErrorResponse> invalidSalary(RuntimeException ex, HttpServletRequest req){
        return build(HttpStatus.BAD_REQUEST, ex.getMessage(), req, null);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> unexpected(Exception ex, HttpServletRequest req) {
        log.error("Unhandled error on {}", req.getRequestURI(), ex);
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "Something went wrong", req, null);
    }

    private ResponseEntity<ErrorResponse> build(HttpStatus s, String msg,
                                                HttpServletRequest req, Map<String, String> fields) {
        return ResponseEntity.status(s).body(new ErrorResponse(
            Instant.now(), s.value(), s.getReasonPhrase(), msg, req.getRequestURI(), fields));
    }
}