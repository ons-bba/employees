package com.example.examenemployee.repositories;

import com.example.examenemployee.entities.Conge;
import com.example.examenemployee.entities.Employe;
import com.example.examenemployee.entities.TypeConge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface CongeRepo extends JpaRepository<Conge, Integer> {

    List<Conge> findByDateDebutGreaterThanEqualAndTypeconge(Date dateDebut , TypeConge typeconge);

    List<Conge> findByTypeconge(TypeConge typeConge);



}
