package com.sportevent.webapp.service;

import com.sportevent.webapp.model.Utilisateur;
import com.sportevent.webapp.repository.UtilisateurProxy;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Data
@Service
public class UtilisateurService {

    @Autowired
    private UtilisateurProxy utilisateurProxy;

    public Iterable<Utilisateur> getUtilisateurs() {
        return utilisateurProxy.getUtilisateurs();
    }

    public Utilisateur getUtilisateur(int id) {
        return utilisateurProxy.getUtilisateur(id);
    }

    public Utilisateur addUtilisateur(Utilisateur utilisateur) {
        Utilisateur savedUtilisateur;

        if (utilisateur.getId_user() == null) {
            // If id is null, then it is a new employee.
            savedUtilisateur = utilisateurProxy.createUtilisateur(utilisateur);
        } else {
            savedUtilisateur = utilisateurProxy.updateUtilisateur(utilisateur);
        }
        return savedUtilisateur;
    }
}
