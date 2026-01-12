package com.academiapp.controller;

import com.academiapp.model.Enseignant;
import com.academiapp.model.Evaluation;
import com.academiapp.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/enseignant")
@RequiredArgsConstructor
public class EnseignantController {

    private final EnseignantService enseignantService;
    private final ModuleService moduleService;
    private final SeanceService seanceService;
    private final EvaluationService evaluationService;
    private final EtudiantService etudiantService;
    private final UserService userService;

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        String email = authentication.getName();
        Enseignant enseignant = enseignantService.findAll().stream()
            .filter(e -> e.getUser().getEmail().equals(email))
            .findFirst()
            .orElseThrow();
        
        model.addAttribute("enseignant", enseignant);
        model.addAttribute("modules", enseignant.getModulesResponsable());
        model.addAttribute("seances", seanceService.findByEnseignantId(enseignant.getId()));
        return "enseignant/dashboard";
    }

    @GetMapping("/modules")
    public String mesModules(Authentication authentication, Model model) {
        String email = authentication.getName();
        Enseignant enseignant = enseignantService.findAll().stream()
            .filter(e -> e.getUser().getEmail().equals(email))
            .findFirst()
            .orElseThrow();
        
        model.addAttribute("modules", enseignant.getModulesResponsable());
        return "enseignant/modules";
    }

    @GetMapping("/modules/{id}/etudiants")
    public String etudiantsModule(@PathVariable Long id, Model model) {
        model.addAttribute("module", moduleService.findById(id));
        model.addAttribute("etudiants", etudiantService.findByModuleId(id));
        return "enseignant/etudiants";
    }

    @GetMapping("/evaluations/module/{moduleId}")
    public String evaluationsModule(@PathVariable Long moduleId, Model model) {
        model.addAttribute("module", moduleService.findById(moduleId));
        model.addAttribute("evaluations", evaluationService.findByModuleId(moduleId));
        model.addAttribute("etudiants", etudiantService.findByModuleId(moduleId));
        return "enseignant/evaluations";
    }

    @GetMapping("/evaluations/nouvelle")
    public String nouvelleEvaluationForm(@RequestParam Long moduleId,
                                          @RequestParam Long etudiantId,
                                          Model model) {
        model.addAttribute("evaluation", new Evaluation());
        model.addAttribute("module", moduleService.findById(moduleId));
        model.addAttribute("etudiant", etudiantService.findById(etudiantId));
        return "enseignant/evaluation-form";
    }

    @PostMapping("/evaluations/sauvegarder")
    public String sauvegarderEvaluation(@ModelAttribute Evaluation evaluation,
                                         @RequestParam Long moduleId,
                                         @RequestParam Long etudiantId,
                                         Authentication authentication,
                                         RedirectAttributes redirectAttributes) {
        try {
            String email = authentication.getName();
            Enseignant enseignant = enseignantService.findAll().stream()
                .filter(e -> e.getUser().getEmail().equals(email))
                .findFirst()
                .orElseThrow();
            
            evaluation.setEnseignant(enseignant);
            evaluation.setModule(moduleService.findById(moduleId));
            evaluation.setEtudiant(etudiantService.findById(etudiantId));
            evaluation.setDateEvaluation(java.time.LocalDateTime.now());
            evaluationService.save(evaluation);
            redirectAttributes.addFlashAttribute("success", "Évaluation enregistrée avec succès");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur: " + e.getMessage());
        }
        return "redirect:/enseignant/evaluations/module/" + moduleId;
    }

    @GetMapping("/emploi-du-temps")
    public String emploiDuTemps(Authentication authentication, Model model) {
        String email = authentication.getName();
        Enseignant enseignant = enseignantService.findAll().stream()
            .filter(e -> e.getUser().getEmail().equals(email))
            .findFirst()
            .orElseThrow();
        
        model.addAttribute("seances", seanceService.findByEnseignantId(enseignant.getId()));
        return "enseignant/emploi-du-temps";
    }
}
