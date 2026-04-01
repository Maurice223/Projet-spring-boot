package com.maurice.Ebank.controller;

import com.maurice.Ebank.models.Operation;
import com.maurice.Ebank.services.OperationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/operations")
@RequiredArgsConstructor
public class OperationController {

    private final OperationService operationService;

    @PostMapping("/add")
    public Operation createOperation(@RequestBody Operation operation) {
        return operationService.saveOperation(operation);
    }

    @GetMapping("/liste/all")
    public List<Operation> listOperations() {
        return operationService.getAllOperations();
    }

    @GetMapping("/compte/{id}")
    public List<Operation> listByCompte(@PathVariable Long id) {
        return operationService.getOperationsByCompte(id);
    }
}