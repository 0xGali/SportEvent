package com.sportevent.api.controller;
import com.sportevent.api.model.Utilisateur;
import com.sportevent.api.service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class UtilisateurController {

    @Autowired
    UtilisateurService utilisateurService;

    @PostMapping("/addUtilisateurs")
    public Utilisateur addUtilisateur(@RequestBody Utilisateur utilisateur) {
        return utilisateurService.addUtilisateur(utilisateur);
    }

    @GetMapping("/getUtilisateurs")
    public Iterable<Utilisateur> getUtilisateurs(){
        return utilisateurService.getUtilisateurs();
    }

    @GetMapping("/getUtilisateur/{id}")
    public Utilisateur getUtilisateur(@PathVariable("id") final int id) {
        Optional<Utilisateur> utilisateur = utilisateurService.getUtilisateur(id);
        if(utilisateur.isPresent()) {
            return utilisateur.get();
        } else {
            return null;
        }
    }

    @PostMapping("/addUtilisateur")
    public Utilisateur createEmployee(@RequestBody Utilisateur utilisateur) {
        return utilisateurService.addUtilisateur(utilisateur);
    }


}
