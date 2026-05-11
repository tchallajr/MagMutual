package com.magmutual.users.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class TriviaControllerTest {

    @Autowired
    MockMvc mvc;

    @Test
    void random_returns200WithFact() throws Exception {
        mvc.perform(get("/api/users/trivia"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.fact").isString())
            .andExpect(jsonPath("$.fact").isNotEmpty());
    }
}
