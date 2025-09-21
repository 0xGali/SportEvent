package com.sportevent.api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.Set;
import lombok.Data;

@Data
@Entity
@Table(name="Utilisateur")
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_user;

    private String prenom;

    private String nom;

    @ManyToMany
    @JoinTable(
            name = "Participation",
            joinColumns = @JoinColumn(name = "id_user"),
            inverseJoinColumns = @JoinColumn(name = "id_event"))
    @JsonIgnore
    private Set<Evenement> participe_a;
}
