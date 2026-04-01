package com.maurice.Ebank.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.maurice.Ebank.models.Compte;
import com.maurice.Ebank.models.Utilisateur;

import com.maurice.Ebank.repository.CompteRepository;
import com.maurice.Ebank.repository.UtilisateurRepository;

@Service
public class CompteService {

    @Autowired
    private CompteRepository compteRepository;

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    // Remplacé "Type" par "TypeCompte" pour éviter le conflit ASM
    public Compte creerCompte(Long userId, double soldeInitial, String typeCompte) {
        Utilisateur user = utilisateurRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        Compte nouveauCompte = new Compte();
        nouveauCompte.setSolde(soldeInitial);
        nouveauCompte.setType(typeCompte); // Utilise le nom de champ corrigé dans ton Entité
        nouveauCompte.setProprietaire(user);

        return compteRepository.save(nouveauCompte);
    }

    public Compte getCompteById(Long id) {
        return compteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Compte non trouvé avec l'id : " + id));
    }

    public List<Compte> getComptesByUtilisateur(Long userId) {
        return compteRepository.findByProprietaireId(userId);
    }
}