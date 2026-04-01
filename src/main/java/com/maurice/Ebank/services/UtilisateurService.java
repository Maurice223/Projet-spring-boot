package com.maurice.Ebank.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.maurice.Ebank.models.Utilisateur;
import com.maurice.Ebank.repository.UtilisateurRepository;

@Service
public class UtilisateurService {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    public Utilisateur creerUtilisateur(Utilisateur utilisateur) {
        if(utilisateurRepository.findByEmail(utilisateur.getEmail()).isPresent()) {
            throw new RuntimeException("Cet email est déjà utilisé.");
        }
        return utilisateurRepository.save(utilisateur);
    }

    public List<Utilisateur> listerTout() {
        return utilisateurRepository.findAll();
    }
}