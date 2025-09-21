package com.sportevent.webapp.controller;

import com.sportevent.webapp.model.Evenement;
import com.sportevent.webapp.model.Utilisateur;
import com.sportevent.webapp.service.EvenementService;
import com.sportevent.webapp.service.UtilisateurService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

@Data
@Controller
public class EvenementController {

    @Autowired
    private EvenementService evenementService;

    @Autowired
    private UtilisateurService utilisateurService;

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
        Iterable<Utilisateur> listUtilisateurs = utilisateurService.getUtilisateurs();
        model.addAttribute("evenement", evenement);
        model.addAttribute("utilisateurs", listUtilisateurs);
        return "addEvenementForm";
    }

    @PostMapping("/addEvenement")
    public ModelAndView addEvenement(@ModelAttribute Evenement evenement, BindingResult result) {
        if (result.hasErrors()) {
            result.getAllErrors().forEach(error -> {
                        System.err.println("Error: " + error);});}
        Utilisateur arbitre = utilisateurService.getUtilisateur(evenement.getArbitreId());
        evenement.setArbitre(arbitre);
        if (evenement.getDate_event_form() != null) {
            // 1. Convertir LocalDate en LocalDateTime (à minuit)
            LocalDateTime localDateTime = evenement.getDate_event_form().atStartOfDay();
            // 2. Convertir LocalDateTime en java.util.Date
            Date dateForApi = Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
            evenement.setDate_event(dateForApi);
        }
        evenementService.addEvenement(evenement);
        return new ModelAndView("redirect:/evenements");
    }
}
