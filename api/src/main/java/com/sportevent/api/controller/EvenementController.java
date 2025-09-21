package com.sportevent.api.controller;

import com.sportevent.api.model.Evenement;
import com.sportevent.api.service.EvenementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class EvenementController {

    @Autowired
    private EvenementService evenementService;

    @GetMapping("/getEvenements")
    public Iterable<Evenement> getEvenements(){
        return evenementService.getEvenements();
    }

    @GetMapping("/getEvenement/{id}")
    public Evenement getEvenement(@PathVariable("id") final int id) {
        Optional<Evenement> evenement = evenementService.getEvenement(id);
        if(evenement.isPresent()) {
            return evenement.get();
        } else {
            return null;
        }
    }

    @PostMapping("/addEvenement")
    public Evenement createEmployee(@RequestBody Evenement evenement) {
        return evenementService.addEvenement(evenement);
    }


}
