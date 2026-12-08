package com.hiretrack;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.hamcrest.Matchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ApplicationControllerTest {
    @Autowired MockMvc mvc;

    @Test
    void createWithRequiredFieldsOnly_returns201AndApplied() throws Exception {
        mvc.perform(post("/api/applications").contentType(APPLICATION_JSON).content("""
            {"companyName":"TestCo","jobTitle":"Dev","workMode":"REMOTE","dateApplied":"2026-11-01"}"""))
           .andExpect(status().isCreated())
           .andExpect(jsonPath("$.status").value("APPLIED"));
    }

    @Test
    void filterByStatusAndWorkMode_returnsOnlyMatches() throws Exception {
        mvc.perform(get("/api/applications").param("status", "OFFER").param("workMode", "REMOTE"))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$.content").isNotEmpty())
           .andExpect(jsonPath("$.content[*].status", everyItem(is("OFFER"))))
           .andExpect(jsonPath("$.content[*].workMode", everyItem(is("REMOTE"))));
    }

    @Test
    void minSalary_matchesOnSalaryMax() throws Exception {
        mvc.perform(get("/api/applications").param("minSalary", "110000").param("size", "50"))
           .andExpect(jsonPath("$.content[*].companyName", hasItem("Apple")));
    }

    @Test
    void invalidTransition_returns409() throws Exception {
        // seed: Facebook is REJECTED (terminal)
        mvc.perform(patch("/api/applications/5/status").contentType(APPLICATION_JSON).content("""
            {"status":"APPLIED"}"""))
           .andExpect(status().isConflict());
    }

    @Test
    void folloup_returns() throws Exception {
        mvc.perform(get("/api/applications/follow-ups").param("days", "28"))
           .andExpect(jsonPath("$.content[*].companyName", hasItem("Apple")));
    }
}