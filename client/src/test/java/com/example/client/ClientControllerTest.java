package com.example.client;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ClientController.class)
class ClientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getAllClients_ShouldReturnListOfClients() throws Exception {
        mockMvc.perform(get("/clients"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    void getClientById_ShouldReturnClient() throws Exception {
        mockMvc.perform(get("/clients/1"))
                .andExpect(status().isOk());
    }

    @Test
    void createClient_ShouldReturnCreatedClient() throws Exception {
        String clientJson = "{\"name\":\"Test User\",\"email\":\"test@example.com\"}";

        mockMvc.perform(post("/clients")
                .contentType(MediaType.APPLICATION_JSON)
                .content(clientJson))
                .andExpect(status().isOk());
    }

    @Test
    void deleteClient_ShouldReturnOk() throws Exception {
        mockMvc.perform(delete("/clients/1"))
                .andExpect(status().isOk());
    }
}
