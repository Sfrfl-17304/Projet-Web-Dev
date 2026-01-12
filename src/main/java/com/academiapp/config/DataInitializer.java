package com.academiapp.config;

import com.academiapp.model.Enseignant;
import com.academiapp.model.Etudiant;
import com.academiapp.model.Evaluation;
import com.academiapp.model.Module;
import com.academiapp.model.Salle;
import com.academiapp.model.Seance;
import com.academiapp.model.User;
import com.academiapp.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final EtudiantRepository etudiantRepository;
    private final EnseignantRepository enseignantRepository;
    private final ModuleRepository moduleRepository;
    private final SalleRepository salleRepository;
    @Lazy
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
            return; // Data already initialized
        }

        // Create Admin
        User adminUser = new User();
        adminUser.setEmail("admin@academiapp.com");
        adminUser.setPassword(passwordEncoder.encode("admin123"));
        adminUser.setNom("Admin");
        adminUser.setPrenom("System");
        adminUser.setRoles(new HashSet<>(Set.of(User.Role.ROLE_ADMIN)));
        adminUser.setEnabled(true);
        userRepository.save(adminUser);

        // Create Enseignants
        User ens1User = new User();
        ens1User.setEmail("prof.dupont@academiapp.com");
        ens1User.setPassword(passwordEncoder.encode("prof123"));
        ens1User.setNom("Dupont");
        ens1User.setPrenom("Jean");
        ens1User.setRoles(new HashSet<>(Set.of(User.Role.ROLE_ENSEIGNANT)));
        ens1User.setEnabled(true);
        userRepository.save(ens1User);

        Enseignant ens1 = new Enseignant();
        ens1.setUser(ens1User);
        ens1.setGrade("Professeur");
        ens1.setSpecialite("Informatique");
        ens1.setChargeHoraire(0);
        ens1.setCompetences(new HashSet<>(Set.of("Java", "Spring Boot", "Database")));
        enseignantRepository.save(ens1);

        User ens2User = new User();
        ens2User.setEmail("prof.martin@academiapp.com");
        ens2User.setPassword(passwordEncoder.encode("prof123"));
        ens2User.setNom("Martin");
        ens2User.setPrenom("Marie");
        ens2User.setRoles(new HashSet<>(Set.of(User.Role.ROLE_ENSEIGNANT)));
        ens2User.setEnabled(true);
        userRepository.save(ens2User);

        Enseignant ens2 = new Enseignant();
        ens2.setUser(ens2User);
        ens2.setGrade("Maître de conférences");
        ens2.setSpecialite("Mathématiques");
        ens2.setChargeHoraire(0);
        ens2.setCompetences(new HashSet<>(Set.of("Algorithmes", "Statistiques")));
        enseignantRepository.save(ens2);

        // Create Etudiants
        User etud1User = new User();
        etud1User.setEmail("ahmed.alami@student.academiapp.com");
        etud1User.setPassword(passwordEncoder.encode("etud123"));
        etud1User.setNom("Alami");
        etud1User.setPrenom("Ahmed");
        etud1User.setRoles(new HashSet<>(Set.of(User.Role.ROLE_ETUDIANT)));
        etud1User.setEnabled(true);
        userRepository.save(etud1User);

        Etudiant etud1 = new Etudiant();
        etud1.setUser(etud1User);
        etud1.setFiliere("Informatique");
        etud1.setNiveau("Licence 3");
        etud1.setGroupeTdTp("Groupe A");
        etud1.setCompetences(new HashSet<>(Set.of("Java", "Python")));
        etudiantRepository.save(etud1);

        User etud2User = new User();
        etud2User.setEmail("fatima.benali@student.academiapp.com");
        etud2User.setPassword(passwordEncoder.encode("etud123"));
        etud2User.setNom("Benali");
        etud2User.setPrenom("Fatima");
        etud2User.setRoles(new HashSet<>(Set.of(User.Role.ROLE_ETUDIANT)));
        etud2User.setEnabled(true);
        userRepository.save(etud2User);

        Etudiant etud2 = new Etudiant();
        etud2.setUser(etud2User);
        etud2.setFiliere("Informatique");
        etud2.setNiveau("Licence 3");
        etud2.setGroupeTdTp("Groupe A");
        etud2.setCompetences(new HashSet<>(Set.of("JavaScript", "HTML", "CSS")));
        etudiantRepository.save(etud2);

        // Create Modules
        Module module1 = Module.builder()
            .nom("Développement Web Avancé")
            .filiere("Informatique")
            .semestre(5)
            .volumeHoraire(60)
            .competencesRequises(new HashSet<>(Set.of("Java", "Spring Boot")))
            .enseignantResponsable(ens1)
            .enseignants(new HashSet<>(Set.of(ens1)))
            .etudiants(new HashSet<>(Set.of(etud1, etud2)))
            .build();
        moduleRepository.save(module1);

        Module module2 = Module.builder()
            .nom("Algorithmes et Structures de Données")
            .filiere("Informatique")
            .semestre(5)
            .volumeHoraire(45)
            .competencesRequises(new HashSet<>(Set.of("Algorithmes")))
            .enseignantResponsable(ens2)
            .enseignants(new HashSet<>(Set.of(ens2)))
            .etudiants(new HashSet<>(Set.of(etud1, etud2)))
            .build();
        moduleRepository.save(module2);

        // Create Salles
        Salle salle1 = Salle.builder()
            .nom("Amphi A")
            .capacite(200)
            .type(Salle.TypeSalle.AMPHI)
            .batiment("Bâtiment A")
            .build();
        salleRepository.save(salle1);

        Salle salle2 = Salle.builder()
            .nom("Salle TD 101")
            .capacite(30)
            .type(Salle.TypeSalle.TD)
            .batiment("Bâtiment B")
            .build();
        salleRepository.save(salle2);

        Salle salle3 = Salle.builder()
            .nom("Labo Info 1")
            .capacite(25)
            .type(Salle.TypeSalle.TP)
            .batiment("Bâtiment C")
            .build();
        salleRepository.save(salle3);

        System.out.println("=== Données initiales créées ===");
        System.out.println("Admin: admin@academiapp.com / admin123");
        System.out.println("Enseignant: prof.dupont@academiapp.com / prof123");
        System.out.println("Étudiant: ahmed.alami@student.academiapp.com / etud123");
    }
}
