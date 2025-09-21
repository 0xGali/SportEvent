package com.sportevent.webapp.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.Set;

@Data
public class Evenement {

    private Integer id_event;
    private String libelle;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date_event_form;

    private java.util.Date date_event;

    private Utilisateur arbitre;

    private Integer arbitreId; // Champ temporaire pour le formulaire

    @JsonIgnore
    private Set<Utilisateur> participants;
}

