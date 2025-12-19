package com.example.car.dto;

public class CarDTO {
    private Long id;
    private String brand;
    private String model;
    private Integer year;
    private Long clientId;
    private ClientDTO client;

    public CarDTO() {
    }

    public CarDTO(Long id, String brand, String model, Integer year, Long clientId) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.clientId = clientId;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public ClientDTO getClient() {
        return client;
    }

    public void setClient(ClientDTO client) {
        this.client = client;
    }
}
