package com.maurice.Ebank.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Compte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double solde;

    // OPTION A : Utiliser un simple String (Plus facile pour commencer)
    private String type; 

    // OPTION B (Recommandée) : Utiliser un Enum (Si tu as créé TypeCompte.java)
    /*
    @Enumerated(EnumType.STRING)
    private TypeCompte type;
    */

    @ManyToOne
    @JoinColumn(name = "utilisateur_id")
    private Utilisateur proprietaire;

    @OneToMany(mappedBy = "compte")
    @JsonIgnore
    private List<Operation> operations;
}