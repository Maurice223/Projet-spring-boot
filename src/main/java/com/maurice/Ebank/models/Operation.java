package com.maurice.Ebank.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Operation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Date date;
    private double montant;

    /*
     * @Enumerated(EnumType.STRING)
     * 
     * @Column(name = "nature_op")
     * private TypeOperation natureOperation; // RENOMMÉ ICI
     */
    @ManyToOne
    @JsonIgnoreProperties("operations")
    private Compte compte;

    private String description;
}