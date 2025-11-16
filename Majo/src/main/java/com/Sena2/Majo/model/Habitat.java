package com.Sena2.Majo.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "habitat")
public class Habitat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_habitat")
    private int id;

    @Column(length = 50)
    private String type;

    @Column(length = 50)
    private String climate;

    @Column(length = 50)
    private String location;

  @ManyToMany(mappedBy = "habitats")
    private List<Animal> animals;
}
