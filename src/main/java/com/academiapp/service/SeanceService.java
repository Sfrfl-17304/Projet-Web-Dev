package com.academiapp.service;

import com.academiapp.model.Seance;
import com.academiapp.repository.SeanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SeanceService {
    
    private final SeanceRepository seanceRepository;

    @Transactional
    public Seance save(Seance seance) {
        // Vérifier les conflits avant de sauvegarder
        List<String> conflits = verifierConflits(seance);
        if (!conflits.isEmpty()) {
            throw new RuntimeException("Conflits détectés: " + String.join(", ", conflits));
        }
        return seanceRepository.save(seance);
    }

    @Transactional(readOnly = true)
    public Seance findById(Long id) {
        return seanceRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Seance not found"));
    }

    @Transactional(readOnly = true)
    public List<Seance> findAll() {
        return seanceRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Seance> findByEnseignantId(Long enseignantId) {
        return seanceRepository.findByEnseignant_Id(enseignantId);
    }

    @Transactional(readOnly = true)
    public List<Seance> findByGroupeTdTp(String groupe) {
        return seanceRepository.findByGroupeTdTp(groupe);
    }

    @Transactional
    public void delete(Long id) {
        seanceRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<String> verifierConflits(Seance seance) {
        List<String> conflits = new ArrayList<>();
        
        // Vérifier conflit de salle
        List<Seance> salleConflits = seanceRepository.findConflictingSalleSeances(
            seance.getSalle().getId(), seance.getDateDebut(), seance.getDateFin());
        if (seance.getId() != null) {
            salleConflits.removeIf(s -> s.getId().equals(seance.getId()));
        }
        if (!salleConflits.isEmpty()) {
            conflits.add("La salle est déjà occupée à ce créneau");
        }
        
        // Vérifier conflit d'enseignant
        List<Seance> enseignantConflits = seanceRepository.findConflictingEnseignantSeances(
            seance.getEnseignant().getId(), seance.getDateDebut(), seance.getDateFin());
        if (seance.getId() != null) {
            enseignantConflits.removeIf(s -> s.getId().equals(seance.getId()));
        }
        if (!enseignantConflits.isEmpty()) {
            conflits.add("L'enseignant est déjà occupé à ce créneau");
        }
        
        // Vérifier conflit de groupe
        List<Seance> groupeConflits = seanceRepository.findConflictingGroupeSeances(
            seance.getGroupeTdTp(), seance.getDateDebut(), seance.getDateFin());
        if (seance.getId() != null) {
            groupeConflits.removeIf(s -> s.getId().equals(seance.getId()));
        }
        if (!groupeConflits.isEmpty()) {
            conflits.add("Le groupe est déjà occupé à ce créneau");
        }
        
        return conflits;
    }
}
