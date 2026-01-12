# Academic Management System

Application Web de Gestion des Enseignants, Étudiants, Modules et Emplois du Temps développée avec **Spring Boot** et **Thymeleaf**.

## 📋 Fonctionnalités

### Gestion des Comptes
- **Trois rôles d'utilisateurs:**
  - **Administrateur**: Gestion complète du système
  - **Enseignant**: Gestion des modules et évaluations
  - **Étudiant**: Consultation des notes et emploi du temps

### Gestion des Étudiants
- Création, modification et suppression d'étudiants
- Informations: nom, prénom, email, filière, niveau, groupe TD/TP
- Gestion des compétences

### Gestion des Enseignants
- Création, modification et suppression d'enseignants
- Informations: grade, spécialité, compétences, charge horaire
- Consultation des modules assignés

### Gestion des Modules
- Création et gestion des modules
- Informations: nom, filière, semestre, volume horaire
- Affectation des enseignants responsables
- Affectation des étudiants aux modules
- Gestion des compétences requises

### Emploi du Temps
- Gestion des salles (amphi, TD, TP, labo)
- Création de séances avec:
  - Module
  - Enseignant
  - Groupe
  - Salle
  - Horaire (date début/fin)
- **Détection automatique des conflits:**
  - Salle déjà occupée
  - Enseignant déjà occupé
  - Groupe déjà occupé

### Suivi et Évaluation
- Saisie des notes par l'enseignant:
  - Note TP (30%)
  - Note DS (40%)
  - Note Projet (20%)
  - Note Participation (10%)
  - Note finale calculée automatiquement
- Feedback pour chaque étudiant
- Consultation des notes par les étudiants

## 🛠️ Technologies Utilisées

### Backend
- **Spring Boot 3.2.1**
- **Spring MVC** - Architecture MVC
- **Spring Data JPA** - Couche DAO
- **Spring Security** - Authentification et autorisation
- **Hibernate** - ORM
- **PostgreSQL** / **H2 Database** - Base de données

### Frontend
- **Thymeleaf** - Moteur de templates
- **Bootstrap 5** - Framework CSS
- **Bootstrap Icons** - Icônes

### Outils
- **Maven** - Gestion des dépendances
- **Lombok** - Réduction du code boilerplate

## 📦 Installation et Démarrage

### Prérequis
- Java 17 ou supérieur
- Maven 3.6+ (ou utiliser le wrapper Maven inclus)

### Configuration de la base de données

Par défaut, l'application utilise **H2 Database** en mémoire (mode développement).

Pour utiliser **PostgreSQL** en production:
1. Décommenter les lignes PostgreSQL dans `application.properties`
2. Créer une base de données PostgreSQL nommée `academic_db`
3. Mettre à jour les identifiants de connexion

### Démarrage de l'application

#### Avec Maven installé:
```bash
mvn spring-boot:run
```

#### Avec Maven Wrapper (Windows):
```powershell
.\mvnw.cmd spring-boot:run
```

#### Avec Maven Wrapper (Linux/Mac):
```bash
./mvnw spring-boot:run
```

L'application sera accessible sur: **http://localhost:8080**

### Console H2 (mode développement)
Accessible sur: **http://localhost:8080/h2-console**
- JDBC URL: `jdbc:h2:mem:academicdb`
- Username: `sa`
- Password: (vide)

## 👤 Comptes de Test

### Administrateur
- **Email:** admin@academiapp.com
- **Mot de passe:** admin123

### Enseignant
- **Email:** prof.dupont@academiapp.com
- **Mot de passe:** prof123

### Étudiant
- **Email:** ahmed.alami@student.academiapp.com
- **Mot de passe:** etud123

## 📁 Structure du Projet

```
src/main/java/com/academiapp/
├── config/                  # Configurations (Security, Data Initializer)
├── controller/              # Contrôleurs MVC
│   ├── HomeController.java
│   ├── AdminController.java
│   ├── EnseignantController.java
│   └── EtudiantController.java
├── model/                   # Entités JPA
│   ├── User.java
│   ├── Etudiant.java
│   ├── Enseignant.java
│   ├── Module.java
│   ├── Salle.java
│   ├── Seance.java
│   └── Evaluation.java
├── repository/              # Repositories Spring Data JPA
├── service/                 # Couche Service (logique métier)
└── AcademicManagementApplication.java

src/main/resources/
├── application.properties   # Configuration de l'application
└── templates/               # Templates Thymeleaf
    ├── index.html
    ├── login.html
    ├── admin/
    ├── enseignant/
    └── etudiant/
```

## 🎯 Fonctionnalités Principales

### Pour l'Administrateur
1. Gérer les étudiants (CRUD)
2. Gérer les enseignants (CRUD)
3. Gérer les modules (CRUD)
4. Affecter enseignants aux modules
5. Affecter étudiants aux modules
6. Gérer les salles
7. Planifier les séances (avec détection de conflits)
8. Consulter les statistiques

### Pour l'Enseignant
1. Consulter ses modules
2. Voir les étudiants inscrits
3. Saisir les évaluations (TP, DS, Projet, Participation)
4. Ajouter des feedbacks
5. Consulter son emploi du temps

### Pour l'Étudiant
1. Consulter ses modules
2. Voir ses notes et feedbacks
3. Consulter son emploi du temps
4. Voir ses informations personnelles

## 🔒 Sécurité

- Authentification basée sur Spring Security
- Gestion des rôles (ADMIN, ENSEIGNANT, ETUDIANT)
- Mots de passe chiffrés avec BCrypt
- Protection CSRF activée
- Contrôle d'accès basé sur les rôles

## 🚀 Développement

### Compiler le projet
```bash
mvn clean compile
```

### Exécuter les tests
```bash
mvn test
```

### Générer le JAR
```bash
mvn clean package
```

Le fichier JAR sera généré dans le dossier `target/`

## 📄 Licence

Ce projet est développé dans un cadre académique.

## 👥 Auteurs

Projet de développement web avancé - Spring Boot + Thymeleaf
