package com.example.car;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/cars-with-client")
public class CarWithClientController {

    @Autowired(required = false)
    private ClientServiceClient clientServiceClient;

    private List<Map<String, Object>> cars = new ArrayList<>();
    private Long idCounter = 1L;

    public CarWithClientController() {
        Map<String, Object> car1 = new HashMap<>();
        car1.put("id", idCounter++);
        car1.put("brand", "Toyota");
        car1.put("model", "Corolla");
        car1.put("year", 2022);
        car1.put("clientId", 1L);
        cars.add(car1);
    }

    @GetMapping
    public List<Map<String, Object>> getAllCarsWithClients() {
        List<Map<String, Object>> result = new ArrayList<>();

        for (Map<String, Object> car : cars) {
            Map<String, Object> carWithClient = new HashMap<>(car);

            if (clientServiceClient != null && car.get("clientId") != null) {
                try {
                    Long clientId = ((Number) car.get("clientId")).longValue();
                    Map<String, Object> client = clientServiceClient.getClientById(clientId);
                    carWithClient.put("client", client);
                } catch (Exception e) {
                    carWithClient.put("client", null);
                    carWithClient.put("clientError", e.getMessage());
                }
            }

            result.add(carWithClient);
        }

        return result;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getCarWithClient(@PathVariable Long id) {
        Optional<Map<String, Object>> carOpt = cars.stream()
                .filter(c -> c.get("id").equals(id))
                .findFirst();

        if (carOpt.isEmpty()) {
            return null;
        }

        Map<String, Object> car = new HashMap<>(carOpt.get());

        if (clientServiceClient != null && car.get("clientId") != null) {
            try {
                Long clientId = ((Number) car.get("clientId")).longValue();
                Map<String, Object> client = clientServiceClient.getClientById(clientId);
                car.put("client", client);
            } catch (Exception e) {
                car.put("client", null);
            }
        }

        return car;
    }
}
