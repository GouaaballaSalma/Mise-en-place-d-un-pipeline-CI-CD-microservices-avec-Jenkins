package com.example.car;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.Map;

@FeignClient(name = "client-service")
public interface ClientServiceClient {

    @GetMapping("/clients/{id}")
    Map<String, Object> getClientById(@PathVariable("id") Long id);

    @GetMapping("/clients")
    java.util.List<Map<String, Object>> getAllClients();
}
