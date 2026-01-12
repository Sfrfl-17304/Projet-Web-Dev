package com.academiapp.service;

import com.academiapp.model.Enseignant;
import com.academiapp.model.Etudiant;
import com.academiapp.model.Module;
import com.academiapp.repository.ModuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ModuleService {
    
    private final ModuleRepository moduleRepository;
    private final EnseignantService enseignantService;
    private final EtudiantService etudiantService;

    @Transactional
    public Module save(Module module) {
        return moduleRepository.save(module);
    }

    @Transactional(readOnly = true)
    public Module findById(Long id) {
        return moduleRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Module not found"));
    }

    @Transactional(readOnly = true)
    public List<Module> findAll() {
        return moduleRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Module> findByFiliere(String filiere) {
        return moduleRepository.findByFiliere(filiere);
    }

    @Transactional
    public void delete(Long id) {
        moduleRepository.deleteById(id);
    }

    @Transactional
    public Module update(Long id, Module module) {
        Module existing = findById(id);
        existing.setNom(module.getNom());
        existing.setFiliere(module.getFiliere());
        existing.setSemestre(module.getSemestre());
        existing.setVolumeHoraire(module.getVolumeHoraire());
        existing.setCompetencesRequises(module.getCompetencesRequises());
        return moduleRepository.save(existing);
    }

    @Transactional
    public void affecterEnseignant(Long moduleId, Long enseignantId) {
        Module module = findById(moduleId);
        Enseignant enseignant = enseignantService.findById(enseignantId);
        
        module.setEnseignantResponsable(enseignant);
        module.getEnseignants().add(enseignant);
        moduleRepository.save(module);
    }

    @Transactional
    public void affecterEtudiants(Long moduleId, List<Long> etudiantIds) {
        Module module = findById(moduleId);
        
        // Recharger les étudiants actuels pour avoir une collection à jour
        Set<Long> etudiantsActuelsIds = module.getEtudiants().stream()
            .map(Etudiant::getId)
            .collect(Collectors.toSet());
        
        for (Long etudiantId : etudiantIds) {
            // Vérifier par ID pour éviter les problèmes d'égalité d'objets
            if (!etudiantsActuelsIds.contains(etudiantId)) {
                Etudiant etudiant = etudiantService.findById(etudiantId);
                module.getEtudiants().add(etudiant);
                etudiantsActuelsIds.add(etudiantId);
            }
        }
        
        moduleRepository.save(module);
    }

    @Transactional
    public void retirerEnseignant(Long moduleId, Long enseignantId) {
        Module module = findById(moduleId);
        module.getEnseignants().removeIf(e -> e.getId().equals(enseignantId));
        if (module.getEnseignantResponsable() != null && 
            module.getEnseignantResponsable().getId().equals(enseignantId)) {
            module.setEnseignantResponsable(null);
        }
        moduleRepository.save(module);
    }

    @Transactional
    public void retirerEtudiant(Long moduleId, Long etudiantId) {
        Module module = findById(moduleId);
        module.getEtudiants().removeIf(e -> e.getId().equals(etudiantId));
        moduleRepository.save(module);
    }
}
