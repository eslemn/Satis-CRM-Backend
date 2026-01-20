package com.eslem.Project.controller.impl;

import com.eslem.Project.Entities.Contract;
import com.eslem.Project.services.IContractService;
import com.eslem.Project.services.ContractRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/contracts")
@RequiredArgsConstructor
public class ContractController {

    private final IContractService contractService;

    @PostMapping("/create")
    public Contract createContract(@RequestBody ContractRequest request) {
        return contractService.createContract(request);
    }
}