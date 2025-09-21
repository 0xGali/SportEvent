package com.sportevent.api.service;

import com.sportevent.api.model.Evenement;
import com.sportevent.api.repository.EvenementRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Data
@Service
public class EvenementService {

    @Autowired
    private EvenementRepository evenementRepository;

    public Iterable<Evenement> getEvenements() {
        return evenementRepository.findAll();
    }

    public Optional<Evenement> getEvenement(final int id) {
        return evenementRepository.findById(id);
    }

    public Evenement addEvenement(Evenement evenement) {
        Evenement savedEvenement = evenementRepository.save(evenement);
        return savedEvenement;
    }
}
