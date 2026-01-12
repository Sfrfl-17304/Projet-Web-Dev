package com.academiapp.service;

import com.academiapp.model.Enseignant;
import com.academiapp.repository.EnseignantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnseignantService {
    
    private final EnseignantRepository enseignantRepository;

    @Transactional
    public Enseignant save(Enseignant enseignant) {
        return enseignantRepository.save(enseignant);
    }

    @Transactional(readOnly = true)
    public Enseignant findById(Long id) {
        return enseignantRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Enseignant not found"));
    }

    @Transactional(readOnly = true)
    public List<Enseignant> findAll() {
        return enseignantRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Enseignant> findBySpecialite(String specialite) {
        return enseignantRepository.findBySpecialite(specialite);
    }

    @Transactional
    public void delete(Long id) {
        enseignantRepository.deleteById(id);
    }

    @Transactional
    public Enseignant update(Long id, Enseignant enseignant) {
        Enseignant existing = findById(id);
        existing.setGrade(enseignant.getGrade());
        existing.setSpecialite(enseignant.getSpecialite());
        existing.setChargeHoraire(enseignant.getChargeHoraire());
        existing.setCompetences(enseignant.getCompetences());
        return enseignantRepository.save(existing);
    }
}
