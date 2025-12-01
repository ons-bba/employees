package com.example.examenemployee.controller;


import com.example.examenemployee.entities.Conge;
import com.example.examenemployee.service.CongeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/Conge")

public class CongeController {

    private final CongeService congeService;

    @PutMapping("/{nom}/{prenom}")

    public Conge ajouterEtAffecterConge (@RequestBody Conge c, @PathVariable String nom, @PathVariable String prenom)
    { return congeService.ajouterEtAffecterConge(c,nom,prenom); }

    @GetMapping
    public void majCongesMaternite() {
        congeService.majCongesMaternite();
    }


}
