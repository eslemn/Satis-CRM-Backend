package com.eslem.Project.services;

import com.eslem.Project.Entities.Contract;

public interface IContractService {
    Contract createContract(ContractRequest request);
}
