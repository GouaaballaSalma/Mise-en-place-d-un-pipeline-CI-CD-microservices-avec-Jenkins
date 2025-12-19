package com.example.car;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CarTest {

    @Test
    void testCarCreation() {
        Car car = new Car(1L, "Toyota", "Corolla", 2022, 1L);

        assertEquals(1L, car.getId());
        assertEquals("Toyota", car.getBrand());
        assertEquals("Corolla", car.getModel());
        assertEquals(2022, car.getYear());
        assertEquals(1L, car.getClientId());
    }

    @Test
    void testCarSetters() {
        Car car = new Car();

        car.setId(2L);
        car.setBrand("Honda");
        car.setModel("Civic");
        car.setYear(2023);
        car.setClientId(2L);

        assertEquals(2L, car.getId());
        assertEquals("Honda", car.getBrand());
        assertEquals("Civic", car.getModel());
        assertEquals(2023, car.getYear());
        assertEquals(2L, car.getClientId());
    }

    @Test
    void testDefaultConstructor() {
        Car car = new Car();
        assertNull(car.getId());
        assertNull(car.getBrand());
    }
}
