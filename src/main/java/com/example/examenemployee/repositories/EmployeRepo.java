package com.example.examenemployee.repositories;

import com.example.examenemployee.entities.BellutinPaieMensuel;
import com.example.examenemployee.entities.Employe;
import com.example.examenemployee.entities.TypeConge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository


public interface EmployeRepo extends JpaRepository<Employe, Integer> {


    boolean existsByNomEAndPrenomE(String nom , String prenom);


    Employe findByNomEAndPrenomE(String nom , String prenom);



        @Query("SELECT e FROM Employe e WHERE e.actif = true")
        List<Employe> findAllActifs();
    }





}
