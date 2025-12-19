package com.example.car;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/cars")
public class CarController {

    private List<Map<String, Object>> cars = new ArrayList<>();
    private Long idCounter = 1L;

    public CarController() {
        // Données initiales
        Map<String, Object> car1 = new HashMap<>();
        car1.put("id", idCounter++);
        car1.put("brand", "Toyota");
        car1.put("model", "Corolla");
        car1.put("year", 2022);
        cars.add(car1);

        Map<String, Object> car2 = new HashMap<>();
        car2.put("id", idCounter++);
        car2.put("brand", "Honda");
        car2.put("model", "Civic");
        car2.put("year", 2023);
        cars.add(car2);
    }

    @GetMapping
    public List<Map<String, Object>> getAllCars() {
        return cars;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getCarById(@PathVariable Long id) {
        return cars.stream()
                .filter(car -> car.get("id").equals(id))
                .findFirst()
                .orElse(null);
    }

    @PostMapping
    public Map<String, Object> createCar(@RequestBody Map<String, Object> car) {
        car.put("id", idCounter++);
        cars.add(car);
        return car;
    }

    @DeleteMapping("/{id}")
    public void deleteCar(@PathVariable Long id) {
        cars.removeIf(car -> car.get("id").equals(id));
    }
}
