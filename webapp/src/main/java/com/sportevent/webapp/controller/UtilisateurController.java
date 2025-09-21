package com.sportevent.webapp.controller;

import com.sportevent.webapp.model.Utilisateur;
import com.sportevent.webapp.service.UtilisateurService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

@Data
@Controller
public class UtilisateurController {

    @Autowired
    private UtilisateurService utilisateurService;

    @GetMapping("/")
    public String home(Model model) {
        return "home";
    }

    @GetMapping("/utilisateurs")
    public String viewUtilisateurs(Model model) {
        Iterable<Utilisateur> listUtilisateurs = utilisateurService.getUtilisateurs();
        model.addAttribute("utilisateurs", listUtilisateurs);
        return "utilisateurs";
    }

    @GetMapping("/utilisateur/{id}")
    public String viewUtilisateur(@PathVariable("id") final int id,Model model) {
        Utilisateur utilisateur = utilisateurService.getUtilisateur(id);
        model.addAttribute("utilisateur", utilisateur);
        return "utilisateur";
    }

    @GetMapping("/addUtilisateurForm")
    public String viewAddUtilisateurForm(Model model) {
        Utilisateur utilisateur = new Utilisateur();
        model.addAttribute("utilisateur", utilisateur);
        return "addUtilisateurForm";
    }

    @PostMapping("/addUtilisateur")
    public ModelAndView addUtilisateur(@ModelAttribute Utilisateur utilisateur) {
        utilisateurService.addUtilisateur(utilisateur);
        return new ModelAndView("redirect:/utilisateurs");
    }


}
