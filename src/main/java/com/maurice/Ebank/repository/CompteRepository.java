package com.maurice.Ebank.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import com.maurice.Ebank.models.Compte;

@Component
public interface CompteRepository extends JpaRepository<Compte, Long> {
    // Liste tous les comptes d'un utilisateur spécifique
    List<Compte> findByProprietaireId(Long userId);
}