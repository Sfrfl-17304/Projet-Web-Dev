package com.academiapp.repository;

import com.academiapp.model.Evaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EvaluationRepository extends JpaRepository<Evaluation, Long> {
    List<Evaluation> findByEtudiant_Id(Long etudiantId);
    List<Evaluation> findByModule_Id(Long moduleId);
    Optional<Evaluation> findByEtudiant_IdAndModule_Id(Long etudiantId, Long moduleId);
}
