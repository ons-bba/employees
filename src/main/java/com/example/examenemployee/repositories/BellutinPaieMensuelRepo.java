package com.example.examenemployee.repositories;

import com.example.examenemployee.entities.BellutinPaieMensuel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface BellutinPaieMensuelRepo extends JpaRepository<BellutinPaieMensuel, Integer> {


}
