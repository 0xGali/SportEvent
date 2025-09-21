package com.sportevent.webapp.service;

import com.sportevent.webapp.model.Evenement;
import com.sportevent.webapp.repository.EvenementProxy;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Data
@Service
public class EvenementService {
    @Autowired
    private EvenementProxy evenementProxy;

    public Iterable<Evenement> getEvenements() {
        return evenementProxy.getEvenements();
    }

    public Evenement getEvenementById(int id) {
        return evenementProxy.getEvenement(id);
    }

    public Evenement addEvenement(Evenement evenement) {
        Evenement savedEvenement;

        if (evenement.getId_event() == null) {
            // If id is null, then it is a new employee.
            savedEvenement = evenementProxy.createEvenement(evenement);
        } else {
            savedEvenement = evenementProxy.updateEvenement(evenement);
        }
        return savedEvenement;
    }
}
