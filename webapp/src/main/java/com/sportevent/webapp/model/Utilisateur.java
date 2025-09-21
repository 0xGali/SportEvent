package com.sportevent.webapp.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Set;
import lombok.Data;

@Data
public class Utilisateur {

    private Integer id_user;

    private String prenom;

    private String nom;

    @JsonIgnore
    private Set<Evenement> participe_a;
}

