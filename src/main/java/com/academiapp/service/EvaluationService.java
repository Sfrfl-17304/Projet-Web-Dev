package com.academiapp.service;

import com.academiapp.model.Evaluation;
import com.academiapp.repository.EvaluationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EvaluationService {
    
    private final EvaluationRepository evaluationRepository;

    @Transactional
    public Evaluation save(Evaluation evaluation) {
        evaluation.setDateEvaluation(LocalDateTime.now());
        return evaluationRepository.save(evaluation);
    }

    @Transactional(readOnly = true)
    public Evaluation findById(Long id) {
        return evaluationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Evaluation not found"));
    }

    @Transactional(readOnly = true)
    public List<Evaluation> findAll() {
        return evaluationRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Evaluation> findByEtudiantId(Long etudiantId) {
        return evaluationRepository.findByEtudiant_Id(etudiantId);
    }

    @Transactional(readOnly = true)
    public List<Evaluation> findByModuleId(Long moduleId) {
        return evaluationRepository.findByModule_Id(moduleId);
    }

    @Transactional
    public void delete(Long id) {
        evaluationRepository.deleteById(id);
    }

    @Transactional
    public Evaluation update(Long id, Evaluation evaluation) {
        Evaluation existing = findById(id);
        existing.setNoteTp(evaluation.getNoteTp());
        existing.setNoteDs(evaluation.getNoteDs());
        existing.setNoteProjet(evaluation.getNoteProjet());
        existing.setNoteParticipation(evaluation.getNoteParticipation());
        existing.setFeedback(evaluation.getFeedback());
        existing.setDateEvaluation(LocalDateTime.now());
        return evaluationRepository.save(existing);
    }
}
