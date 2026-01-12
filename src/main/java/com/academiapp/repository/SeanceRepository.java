package com.academiapp.repository;

import com.academiapp.model.Seance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SeanceRepository extends JpaRepository<Seance, Long> {
    List<Seance> findByEnseignant_Id(Long enseignantId);
    List<Seance> findByGroupeTdTp(String groupeTdTp);
    List<Seance> findBySalle_Id(Long salleId);
    
    @Query("SELECT s FROM Seance s WHERE s.salle.id = :salleId AND " +
           "((s.dateDebut BETWEEN :debut AND :fin) OR (s.dateFin BETWEEN :debut AND :fin) OR " +
           "(s.dateDebut <= :debut AND s.dateFin >= :fin))")
    List<Seance> findConflictingSalleSeances(@Param("salleId") Long salleId,
                                               @Param("debut") LocalDateTime debut,
                                               @Param("fin") LocalDateTime fin);
    
    @Query("SELECT s FROM Seance s WHERE s.enseignant.id = :enseignantId AND " +
           "((s.dateDebut BETWEEN :debut AND :fin) OR (s.dateFin BETWEEN :debut AND :fin) OR " +
           "(s.dateDebut <= :debut AND s.dateFin >= :fin))")
    List<Seance> findConflictingEnseignantSeances(@Param("enseignantId") Long enseignantId,
                                                     @Param("debut") LocalDateTime debut,
                                                     @Param("fin") LocalDateTime fin);
    
    @Query("SELECT s FROM Seance s WHERE s.groupeTdTp = :groupe AND " +
           "((s.dateDebut BETWEEN :debut AND :fin) OR (s.dateFin BETWEEN :debut AND :fin) OR " +
           "(s.dateDebut <= :debut AND s.dateFin >= :fin))")
    List<Seance> findConflictingGroupeSeances(@Param("groupe") String groupe,
                                                @Param("debut") LocalDateTime debut,
                                                @Param("fin") LocalDateTime fin);
}
