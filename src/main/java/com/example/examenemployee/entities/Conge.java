package com.example.examenemployee.entities;


import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@EqualsAndHashCode

public class Conge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idConge;
    private String description;
    private int nbJours ;

    @Enumerated(EnumType.STRING)
    private TypeConge typeconge;

    private Date dateDebut ;

    @ManyToOne

    private Employe employe;







}
