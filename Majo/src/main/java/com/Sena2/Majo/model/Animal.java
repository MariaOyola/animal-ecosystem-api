package com.Sena2.Majo.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "animal")
public class Animal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_animal")
    private int id;

    @Column(length = 50)
    private String name;

    @ManyToOne
    @JoinColumn(name = "id_species")
    private Species species;

    @ManyToOne
    @JoinColumn(name = "id_cycle")
    private LifeCycle lifeCycle;

    @ManyToOne
    @JoinColumn(name = "id_behavior")
    private Behavior behavior;

    @ManyToMany
    @JoinTable(
            name = "animal_habitat",
            joinColumns = @JoinColumn(name = "id_animal"),
            inverseJoinColumns = @JoinColumn(name = "id_habitat")
    )
    private List<Habitat> habitats;

    @ManyToMany
    @JoinTable(
            name = "animal_food",
            joinColumns = @JoinColumn(name = "id_animal"),
            inverseJoinColumns = @JoinColumn(name = "id_food")
    )
    private List<Food> food;

}
