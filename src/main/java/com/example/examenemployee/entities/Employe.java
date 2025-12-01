package com.example.examenemployee.entities;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@EqualsAndHashCode

public class Employe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int matricule;
    private String nomE;
    private String prenomE;
    private int nbJoursCongeAnnuel;
    private float salaireMoyen;

    @OneToMany(cascade = CascadeType.ALL,mappedBy = "employe")
            @JsonIgnore
    List<Conge> conge ;


    @OneToMany(cascade = CascadeType.ALL )
    List<BellutinPaieMensuel>  bellutinPaieMensuel ;





}
