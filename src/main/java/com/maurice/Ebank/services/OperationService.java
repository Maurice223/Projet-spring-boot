package com.maurice.Ebank.services;

import com.maurice.Ebank.models.Operation;
import com.maurice.Ebank.repository.OperationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor // Génère le constructeur pour l'injection
public class OperationService {

    private final OperationRepository operationRepository;

    public Operation saveOperation(Operation operation) {
        operation.setDate(new Date()); // On force la date du jour
        return operationRepository.save(operation);
    }

    public List<Operation> getAllOperations() {
        return operationRepository.findAll();
    }

    public List<Operation> getOperationsByCompte(Long compteId) {
        return operationRepository.findByCompteId(compteId);
    }
}