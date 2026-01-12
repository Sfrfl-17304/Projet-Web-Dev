package com.academiapp.repository;

import com.academiapp.model.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    Optional<Etudiant> findByUser_Email(String email);
    List<Etudiant> findByFiliere(String filiere);
    List<Etudiant> findByGroupeTdTp(String groupeTdTp);
    
    @Query("SELECT e FROM Etudiant e JOIN e.modules m WHERE m.id = :moduleId")
    List<Etudiant> findByModuleId(Long moduleId);
    
    @Modifying
    @Query(value = "DELETE FROM module_etudiants WHERE etudiant_id = :etudiantId", nativeQuery = true)
    void removeFromAllModules(Long etudiantId);
}
