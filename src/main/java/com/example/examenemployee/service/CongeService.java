package com.example.examenemployee.service;


import com.example.examenemployee.entities.Conge;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;



public interface CongeService {

    public Conge ajouterEtAffecterConge(Conge c ,String nom, String prenom);

    public void majCongesMaternite() ;



}
