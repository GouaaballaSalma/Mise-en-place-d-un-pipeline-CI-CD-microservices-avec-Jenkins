package com.example.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;
import java.util.Map;

@FeignClient(name = "car-service")
public interface CarServiceClient {

    @GetMapping("/cars/{id}")
    Map<String, Object> getCarById(@PathVariable("id") Long id);

    @GetMapping("/cars")
    List<Map<String, Object>> getAllCars();
}
