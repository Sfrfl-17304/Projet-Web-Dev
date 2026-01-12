package com.academiapp.service;

import com.academiapp.model.Salle;
import com.academiapp.repository.SalleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SalleService {
    
    private final SalleRepository salleRepository;

    @Transactional
    public Salle save(Salle salle) {
        return salleRepository.save(salle);
    }

    @Transactional(readOnly = true)
    public Salle findById(Long id) {
        return salleRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Salle not found"));
    }

    @Transactional(readOnly = true)
    public List<Salle> findAll() {
        return salleRepository.findAll();
    }

    @Transactional
    public void delete(Long id) {
        salleRepository.deleteById(id);
    }
}
