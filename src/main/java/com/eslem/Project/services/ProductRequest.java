package com.eslem.Project.services;

import lombok.Data;

@Data
public class ProductRequest {
    private String name;
    private String description;
    private Double unitPrice;
    private Integer stockAmount;
}