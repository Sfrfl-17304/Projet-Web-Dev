package com.academiapp.service;

import com.academiapp.model.Etudiant;
import com.academiapp.repository.EtudiantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EtudiantService {
    
    private final EtudiantRepository etudiantRepository;

    @Transactional
    public Etudiant save(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    @Transactional(readOnly = true)
    public Etudiant findById(Long id) {
        return etudiantRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Etudiant not found"));
    }

    @Transactional(readOnly = true)
    public List<Etudiant> findAll() {
        return etudiantRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Etudiant> findByFiliere(String filiere) {
        return etudiantRepository.findByFiliere(filiere);
    }

    @Transactional(readOnly = true)
    public List<Etudiant> findByGroupeTdTp(String groupe) {
        return etudiantRepository.findByGroupeTdTp(groupe);
    }

    @Transactional(readOnly = true)
    public List<Etudiant> findByModuleId(Long moduleId) {
        return etudiantRepository.findByModuleId(moduleId);
    }

    @Transactional
    public void delete(Long id) {
        // Use native query to directly remove from join table - avoids Hibernate issues
        etudiantRepository.removeFromAllModules(id);
        
        // Now delete the student
        etudiantRepository.deleteById(id);
    }

    @Transactional
    public Etudiant update(Long id, Etudiant etudiant) {
        Etudiant existing = findById(id);
        existing.setFiliere(etudiant.getFiliere());
        existing.setNiveau(etudiant.getNiveau());
        existing.setGroupeTdTp(etudiant.getGroupeTdTp());
        existing.setCompetences(etudiant.getCompetences());
        return etudiantRepository.save(existing);
    }
}
