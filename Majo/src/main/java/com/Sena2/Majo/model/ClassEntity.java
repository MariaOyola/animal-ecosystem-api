package com.Sena2.Majo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;


@Entity
@Table(name = "class_entity")
public class ClassEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_class")
    private int id;

    @Column(length = 50)
    private String name;

    
    @ManyToOne
    @JoinColumn(name = "id_kingdom")
    private Kingdom kingdom;

    @OneToMany(mappedBy = "classEntity")
    private List<Species> species;

}
