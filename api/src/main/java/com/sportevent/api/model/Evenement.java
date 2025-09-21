package com.sportevent.api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;
import java.util.Set;

@Data
@Entity
@Table(name="Evenement")
public class Evenement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_event;
    private String libelle;
    private Date date_event;
    @OneToOne
    @JoinColumn(name = "id_arbitre")
    private Utilisateur arbitre;

    @ManyToMany
    @JoinTable(
            name = "Participation",
            joinColumns = @JoinColumn(name = "id_event"),
            inverseJoinColumns = @JoinColumn(name = "id_user"))
    @JsonIgnore
    private Set<Utilisateur> participants;
}
