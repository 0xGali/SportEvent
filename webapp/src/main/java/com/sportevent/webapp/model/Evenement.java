package com.sportevent.webapp.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.util.Date;
import java.util.Set;

@Data
public class Evenement {

    private Integer id_event;
    private String libelle;
    private Date date_event;

    private Utilisateur arbitre;

    @JsonIgnore
    private Set<Utilisateur> participants;
}

