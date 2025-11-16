package com.Sena2.Majo.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "life_cycle")
public class LifeCycle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cycle")
    private int id;

    @Column(length = 50)
    private String stage;

    @Column(length = 50)
    private String duration;

        @OneToMany(mappedBy = "lifeCycle")
    private List<Animal> animals;
}
