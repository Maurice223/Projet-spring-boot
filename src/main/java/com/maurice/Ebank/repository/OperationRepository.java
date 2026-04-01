package com.maurice.Ebank.repository;

import com.maurice.Ebank.models.Operation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OperationRepository extends JpaRepository<Operation, Long> {
    // Permet de retrouver toutes les opérations d'un compte spécifique
    List<Operation> findByCompteId(Long compteId);
}