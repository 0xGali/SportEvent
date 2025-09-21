package com.sportevent.webapp.controller;

import com.sportevent.webapp.model.Evenement;
import com.sportevent.webapp.service.EvenementService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Data
@Controller
public class EvenementController {

    @Autowired
    private EvenementService evenementService;

    @GetMapping("/evenements")
    public String viewEvenements(Model model) {
        Iterable<Evenement> listEvenements = evenementService.getEvenements();
        model.addAttribute("evenements", listEvenements);
        return "evenements";
    }

    @GetMapping("/evenement/{id}")
    public String viewEvenement(Model model, @PathVariable int id) {
        Evenement evenement = evenementService.getEvenementById(id);
        model.addAttribute("evenement", evenement);
        return "evenement";
    }

    @GetMapping("/addEvenementForm")
    public String viewAddUtilisateurForm(Model model) {
        Evenement evenement = new Evenement();
        model.addAttribute("evenement", evenement);
        return "addEvenementForm";
    }
}
