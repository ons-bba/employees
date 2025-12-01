package com.example.examenemployee.controller;


import com.example.examenemployee.entities.Employe;
import com.example.examenemployee.entities.TypeConge;
import com.example.examenemployee.service.EmployeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/employe")

public class EmployeController {

    private final EmployeService employeService;


    @PostMapping

    public Employe ajouterEmploye (@RequestBody Employe e) { return employeService.ajouterEmploye(e) ;}


    @GetMapping("{dateDebut}/{typeConge}")
    public List<Employe> afficherEmployesCongeDateDebutEtType
            ( @PathVariable  Date dateDebut, @PathVariable TypeConge typeConge)
    { return employeService.afficherEmployesCongeDateDebutEtType(dateDebut, typeConge);

    }






}
