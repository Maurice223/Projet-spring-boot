package com.maurice.Ebank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.maurice.Ebank.models.Utilisateur;
import com.maurice.Ebank.services.UtilisateurService;

@RestController
@RequestMapping("/utilisateurs")
public class UtilisateurController {

    @Autowired
    private UtilisateurService utilisateurService;

    @PostMapping("/save")
    public ResponseEntity<Utilisateur> create(@RequestBody Utilisateur user) {
        return ResponseEntity.ok(utilisateurService.creerUtilisateur(user));
    }

    @GetMapping
    public List<Utilisateur> getAll() {
        return utilisateurService.listerTout();
    }
}