# Ebank - Système de Gestion Bancaire

Application de gestion bancaire développée avec **Spring Boot 3.4.1** et **Java 21**.

## 🚀 Fonctionnalités
* **Gestion des Utilisateurs** : Création et suivi des clients.
* **Gestion des Comptes** : Support des comptes Courants et Épargne.
* **Opérations Bancaires** : Enregistrement des dépôts et retraits avec historique.
* **Architecture JPA** : Relation One-To-Many entre Utilisateurs, Comptes et Opérations.

## 🛠 Technologies
* **Backend** : Spring Boot, Spring Data JPA, Hibernate.
* **Base de données** : MySQL 8.0.
* **Outils** : Maven, Lombok.

## ⚙️ Configuration
1. Clonez le projet.
2. Configurez votre base de données dans `src/main/resources/application.properties`.
3. Lancez l'application avec : `./mvnw spring-boot:run`.
