package com.example.examenemployee.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@EqualsAndHashCode


public class BellutinPaieMensuel {

@Id
@GeneratedValue(strategy= GenerationType.IDENTITY)

private int idBP;
    private int mois;
    private int annee;
    private float montant;



}
