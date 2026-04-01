package com.maurice.Ebank.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.maurice.Ebank.models.Utilisateur;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
    // Optionnel : trouver un utilisateur par son email
     Optional<Utilisateur> findByEmail(String email);
}
