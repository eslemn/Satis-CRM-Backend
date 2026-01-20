package com.eslem.Project.services;

import lombok.Data;

@Data
public class ContractRequest {
    private long offerId;
    private String description;
    private String signature;
}
