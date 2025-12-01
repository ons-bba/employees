package com.example.examenemployee.service;

import com.example.examenemployee.entities.Employe;
import com.example.examenemployee.entities.TypeConge;

import java.util.Date;
import java.util.List;

public interface EmployeService {


    public Employe ajouterEmploye (Employe e) ;

    public List<Employe> afficherEmployesCongeDateDebutEtType(Date dateDebut, TypeConge typeConge);
}
