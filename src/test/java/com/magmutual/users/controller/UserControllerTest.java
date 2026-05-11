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
class UserControllerTest {

    @Autowired
    MockMvc mvc;

    @Test
    void getUser_returnUser() throws Exception {
        mvc.perform(get("/api/users/100"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(100));
    }

    @Test
    void getUser_missingReturn404WithError() throws Exception {
        mvc.perform(get("/api/users/99999"))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void getUser_invalidIdReturn400() throws Exception {
        mvc.perform(get("/api/users/0"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    void listUsers_returnsPaginated() throws Exception {
        mvc.perform(get("/api/users").param("size", "10"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.content.length()").value(10))
            .andExpect(jsonPath("$.totalElements").value(1000));
    }

    @Test
    void listUsers_byProfession() throws Exception {
        mvc.perform(get("/api/users").param("profession", "doctor"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.totalElements").value(192))
            .andExpect(jsonPath("$.content[0].profession").value("doctor"));
    }

    @Test
    void listUsers_pageBeyondLastReturnEmptyContent() throws Exception {
        mvc.perform(get("/api/users").param("page", "999").param("size", "10"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.content.length()").value(0))
            .andExpect(jsonPath("$.totalElements").value(1000));
    }

    @Test
    void listUsers_invalidPageSizeReturn400() throws Exception {
        mvc.perform(get("/api/users").param("size", "5000"))
            .andExpect(status().isBadRequest());
    }

    @Test
    void listUsers_invalidDateReturn400() throws Exception {
        mvc.perform(get("/api/users").param("from", "christmas"))
            .andExpect(status().isBadRequest());
    }

    @Test
    void swaggerUi_isReachable() throws Exception {
        mvc.perform(get("/v3/api-docs"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.openapi").exists())
            .andExpect(jsonPath("$.info.title").value("MagMutual Users API"));
    }
}
