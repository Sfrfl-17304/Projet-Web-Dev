package com.academiapp.repository;

import com.academiapp.model.Module;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ModuleRepository extends JpaRepository<Module, Long> {
    List<Module> findByFiliere(String filiere);
    List<Module> findBySemestre(Integer semestre);
    List<Module> findByEnseignantResponsable_Id(Long enseignantId);
}
