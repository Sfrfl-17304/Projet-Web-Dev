package com.academiapp.controller;

import com.academiapp.model.Enseignant;
import com.academiapp.model.Etudiant;
import com.academiapp.model.Module;
import com.academiapp.model.Salle;
import com.academiapp.model.Seance;
import com.academiapp.model.User;
import com.academiapp.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;
    private final EtudiantService etudiantService;
    private final EnseignantService enseignantService;
    private final ModuleService moduleService;
    private final SalleService salleService;
    private final SeanceService seanceService;
    private final PasswordEncoder passwordEncoder;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalEtudiants", etudiantService.findAll().size());
        model.addAttribute("totalEnseignants", enseignantService.findAll().size());
        model.addAttribute("totalModules", moduleService.findAll().size());
        model.addAttribute("totalSeances", seanceService.findAll().size());
        return "admin/dashboard";
    }

    // === GESTION DES ÉTUDIANTS ===
    @GetMapping("/etudiants")
    public String listeEtudiants(Model model) {
        model.addAttribute("etudiants", etudiantService.findAll());
        return "admin/etudiants/liste";
    }

    @GetMapping("/etudiants/nouveau")
    public String nouveauEtudiantForm(Model model) {
        model.addAttribute("etudiant", new Etudiant());
        return "admin/etudiants/form";
    }

    @PostMapping("/etudiants/nouveau")
    public String creerEtudiant(@ModelAttribute Etudiant etudiant,
                                @RequestParam String email,
                                @RequestParam String password,
                                RedirectAttributes redirectAttributes) {
        try {
            User user = User.builder()
                .email(email)
                .password(passwordEncoder.encode(password))
                .nom(etudiant.getUser() != null ? etudiant.getUser().getNom() : "")
                .prenom(etudiant.getUser() != null ? etudiant.getUser().getPrenom() : "")
                .roles(new HashSet<>(Set.of(User.Role.ROLE_ETUDIANT)))
                .enabled(true)
                .build();
            
            userService.save(user);
            etudiant.setUser(user);
            etudiantService.save(etudiant);
            redirectAttributes.addFlashAttribute("success", "Étudiant créé avec succès");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur: " + e.getMessage());
        }
        return "redirect:/admin/etudiants";
    }

    @GetMapping("/etudiants/{id}/modifier")
    public String modifierEtudiantForm(@PathVariable Long id, Model model) {
        model.addAttribute("etudiant", etudiantService.findById(id));
        return "admin/etudiants/form";
    }

    @PostMapping("/etudiants/{id}/modifier")
    public String modifierEtudiant(@PathVariable Long id, @ModelAttribute Etudiant etudiant,
                                    RedirectAttributes redirectAttributes) {
        try {
            etudiantService.update(id, etudiant);
            redirectAttributes.addFlashAttribute("success", "Étudiant modifié avec succès");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur: " + e.getMessage());
        }
        return "redirect:/admin/etudiants";
    }

    @GetMapping("/etudiants/{id}/supprimer")
    public String supprimerEtudiant(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            etudiantService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Étudiant supprimé avec succès");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur: " + e.getMessage());
        }
        return "redirect:/admin/etudiants";
    }

    // === GESTION DES ENSEIGNANTS ===
    @GetMapping("/enseignants")
    public String listeEnseignants(Model model) {
        model.addAttribute("enseignants", enseignantService.findAll());
        return "admin/enseignants/liste";
    }

    @GetMapping("/enseignants/nouveau")
    public String nouveauEnseignantForm(Model model) {
        model.addAttribute("enseignant", new Enseignant());
        return "admin/enseignants/form";
    }

    @PostMapping("/enseignants/nouveau")
    public String creerEnseignant(@ModelAttribute Enseignant enseignant,
                                  @RequestParam String email,
                                  @RequestParam String password,
                                  RedirectAttributes redirectAttributes) {
        try {
            User user = User.builder()
                .email(email)
                .password(passwordEncoder.encode(password))
                .nom(enseignant.getUser() != null ? enseignant.getUser().getNom() : "")
                .prenom(enseignant.getUser() != null ? enseignant.getUser().getPrenom() : "")
                .roles(new HashSet<>(Set.of(User.Role.ROLE_ENSEIGNANT)))
                .enabled(true)
                .build();
            
            userService.save(user);
            enseignant.setUser(user);
            enseignantService.save(enseignant);
            redirectAttributes.addFlashAttribute("success", "Enseignant créé avec succès");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur: " + e.getMessage());
        }
        return "redirect:/admin/enseignants";
    }

    @GetMapping("/enseignants/{id}/supprimer")
    public String supprimerEnseignant(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            Enseignant enseignant = enseignantService.findById(id);
            
            // Retirer l'enseignant de tous les modules où il est associé
            for (Module module : enseignant.getModulesAssocies()) {
                module.getEnseignants().remove(enseignant);
                moduleService.save(module);
            }
            
            // Retirer la responsabilité des modules
            for (Module module : enseignant.getModulesResponsable()) {
                module.setEnseignantResponsable(null);
                moduleService.save(module);
            }
            
            enseignantService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Enseignant supprimé avec succès");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur: " + e.getMessage());
        }
        return "redirect:/admin/enseignants";
    }

    // === GESTION DES MODULES ===
    @GetMapping("/modules")
    public String listeModules(Model model) {
        model.addAttribute("modules", moduleService.findAll());
        return "admin/modules/liste";
    }

    @GetMapping("/modules/nouveau")
    public String nouveauModuleForm(Model model) {
        model.addAttribute("module", new Module());
        model.addAttribute("enseignants", enseignantService.findAll());
        return "admin/modules/form";
    }

    @PostMapping("/modules/nouveau")
    public String creerModule(@ModelAttribute Module module, RedirectAttributes redirectAttributes) {
        try {
            moduleService.save(module);
            redirectAttributes.addFlashAttribute("success", "Module créé avec succès");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur: " + e.getMessage());
        }
        return "redirect:/admin/modules";
    }

    @GetMapping("/modules/{id}/affecter")
    public String affecterModuleForm(@PathVariable Long id, Model model) {
        model.addAttribute("module", moduleService.findById(id));
        model.addAttribute("enseignants", enseignantService.findAll());
        model.addAttribute("etudiants", etudiantService.findAll());
        return "admin/modules/affecter";
    }

    @PostMapping("/modules/{id}/affecter-enseignant")
    public String affecterEnseignant(@PathVariable Long id,
                                      @RequestParam Long enseignantId,
                                      RedirectAttributes redirectAttributes) {
        try {
            moduleService.affecterEnseignant(id, enseignantId);
            redirectAttributes.addFlashAttribute("success", "Enseignant affecté avec succès");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur: " + e.getMessage());
        }
        return "redirect:/admin/modules/" + id + "/affecter";
    }

    @PostMapping("/modules/{id}/affecter-etudiants")
    public String affecterEtudiants(@PathVariable Long id,
                                     @RequestParam List<Long> etudiantIds,
                                     RedirectAttributes redirectAttributes) {
        try {
            moduleService.affecterEtudiants(id, etudiantIds);
            redirectAttributes.addFlashAttribute("success", "Étudiants affectés avec succès");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur: " + e.getMessage());
        }
        return "redirect:/admin/modules/" + id + "/affecter";
    }

    // === GESTION DES SALLES ===
    @GetMapping("/salles")
    public String listeSalles(Model model) {
        model.addAttribute("salles", salleService.findAll());
        return "admin/salles/liste";
    }

    @GetMapping("/salles/nouvelle")
    public String nouvelleSalleForm(Model model) {
        model.addAttribute("salle", new Salle());
        return "admin/salles/form";
    }

    @PostMapping("/salles/nouvelle")
    public String creerSalle(@ModelAttribute Salle salle, RedirectAttributes redirectAttributes) {
        try {
            salleService.save(salle);
            redirectAttributes.addFlashAttribute("success", "Salle créée avec succès");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur: " + e.getMessage());
        }
        return "redirect:/admin/salles";
    }

    // === GESTION DES SÉANCES ===
    @GetMapping("/seances")
    public String listeSeances(Model model) {
        model.addAttribute("seances", seanceService.findAll());
        return "admin/seances/liste";
    }

    @GetMapping("/seances/nouvelle")
    public String nouvelleSeanceForm(Model model) {
        model.addAttribute("seance", new Seance());
        model.addAttribute("modules", moduleService.findAll());
        model.addAttribute("enseignants", enseignantService.findAll());
        model.addAttribute("salles", salleService.findAll());
        return "admin/seances/form";
    }

    @PostMapping("/seances/nouvelle")
    public String creerSeance(@ModelAttribute Seance seance, RedirectAttributes redirectAttributes) {
        try {
            seanceService.save(seance);
            redirectAttributes.addFlashAttribute("success", "Séance créée avec succès");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur: " + e.getMessage());
        }
        return "redirect:/admin/seances";
    }
}
