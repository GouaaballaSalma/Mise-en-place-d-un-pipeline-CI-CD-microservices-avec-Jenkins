package com.example.car;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CarController.class)
class CarControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getAllCars_ShouldReturnListOfCars() throws Exception {
        mockMvc.perform(get("/cars"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    void getCarById_ShouldReturnCar() throws Exception {
        mockMvc.perform(get("/cars/1"))
                .andExpect(status().isOk());
    }

    @Test
    void createCar_ShouldReturnCreatedCar() throws Exception {
        String carJson = "{\"brand\":\"BMW\",\"model\":\"X5\",\"year\":2023}";

        mockMvc.perform(post("/cars")
                .contentType(MediaType.APPLICATION_JSON)
                .content(carJson))
                .andExpect(status().isOk());
    }

    @Test
    void deleteCar_ShouldReturnOk() throws Exception {
        mockMvc.perform(delete("/cars/1"))
                .andExpect(status().isOk());
    }
}
