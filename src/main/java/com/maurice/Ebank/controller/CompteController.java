package com.maurice.Ebank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.maurice.Ebank.models.Compte;
import com.maurice.Ebank.services.CompteService;

@RestController
@RequestMapping("/comptes")
public class CompteController {

    @Autowired
    private CompteService bankService;

    @PostMapping("/{userId}")
    public Compte create(@PathVariable Long userId, @RequestBody Compte details) {
        return bankService.creerCompte(userId, details.getSolde(), details.getType());
    }

    // Récupérer un compte spécifique par son ID
    @GetMapping("/{id}")
    public Compte getCompte(@PathVariable Long id) {
        return bankService.getCompteById(id);
    }

    // Récupérer tous les comptes d'un utilisateur spécifique
    @GetMapping("/utilisateur/{userId}")
    public List<Compte> getComptesByUser(@PathVariable Long userId) {
        return bankService.getComptesByUtilisateur(userId);
    }
}