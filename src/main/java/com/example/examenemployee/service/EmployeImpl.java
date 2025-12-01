package com.example.examenemployee.service;


import com.example.examenemployee.entities.Conge;
import com.example.examenemployee.entities.Employe;
import com.example.examenemployee.entities.TypeConge;
import com.example.examenemployee.repositories.CongeRepo;
import com.example.examenemployee.repositories.EmployeRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j

public class EmployeImpl implements EmployeService {

    private final EmployeRepo employeRepo;
    private final CongeRepo congeRepo;

    @Override
    public Employe ajouterEmploye(Employe e) {
        return employeRepo.save(e);
    }

    @Override
    public List<Employe> afficherEmployesCongeDateDebutEtType(Date dateDebut, TypeConge typeConge) {


        List<Conge> conges = congeRepo.findByDateDebutGreaterThanEqualAndTypeconge(dateDebut, typeConge);

        List<Employe> employesDateType = new ArrayList<>();

        conges.forEach(conge -> {

            employesDateType.add(conge.getEmploye());

        });

        return employesDateType;


    }

}

