package com.academiapp.controller;

import com.academiapp.model.Etudiant;
import com.academiapp.service.EtudiantService;
import com.academiapp.service.EvaluationService;
import com.academiapp.service.SeanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/etudiant")
@RequiredArgsConstructor
public class EtudiantController {

    private final EtudiantService etudiantService;
    private final EvaluationService evaluationService;
    private final SeanceService seanceService;

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        String email = authentication.getName();
        Etudiant etudiant = etudiantService.findAll().stream()
            .filter(e -> e.getUser().getEmail().equals(email))
            .findFirst()
            .orElseThrow();
        
        model.addAttribute("etudiant", etudiant);
        model.addAttribute("modules", etudiant.getModules());
        return "etudiant/dashboard";
    }

    @GetMapping("/notes")
    public String mesNotes(Authentication authentication, Model model) {
        String email = authentication.getName();
        Etudiant etudiant = etudiantService.findAll().stream()
            .filter(e -> e.getUser().getEmail().equals(email))
            .findFirst()
            .orElseThrow();
        
        model.addAttribute("evaluations", evaluationService.findByEtudiantId(etudiant.getId()));
        return "etudiant/notes";
    }

    @GetMapping("/emploi-du-temps")
    public String emploiDuTemps(Authentication authentication, Model model) {
        String email = authentication.getName();
        Etudiant etudiant = etudiantService.findAll().stream()
            .filter(e -> e.getUser().getEmail().equals(email))
            .findFirst()
            .orElseThrow();
        
        model.addAttribute("seances", seanceService.findByGroupeTdTp(etudiant.getGroupeTdTp()));
        return "etudiant/emploi-du-temps";
    }

    @GetMapping("/modules")
    public String mesModules(Authentication authentication, Model model) {
        String email = authentication.getName();
        Etudiant etudiant = etudiantService.findAll().stream()
            .filter(e -> e.getUser().getEmail().equals(email))
            .findFirst()
            .orElseThrow();
        
        model.addAttribute("modules", etudiant.getModules());
        return "etudiant/modules";
    }
}
