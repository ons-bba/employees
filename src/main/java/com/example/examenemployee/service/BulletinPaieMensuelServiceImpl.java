package com.example.examenemployee.service;


import com.example.examenemployee.entities.Employe;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@Transactional
@RequiredArgsConstructor


public class BulletinPaieMensuelServiceImpl implements BulletinPaieMensuelService {



    public void calculerSalaireEtGenererBP() {
        // 1) Récupérer tous les employés éligibles à la paie.
        List<Employe> employes = employeRepository.findAllActifs(); // méthode repo supposée, sinon findAll()

        // 2) Déterminer la période du bulletin (ex: mois courant).
        LocalDate periode = LocalDate.now().withDayOfMonth(1);

        for (Employe e : employes) {
            // 3) Calculer le salaire journalier = salaire_moyen / 22 (arrondi financier).
            BigDecimal salaireJournalier = e.getSalaireMoyen()
                    .divide(BigDecimal.valueOf(22), 2, RoundingMode.HALF_UP);

            // 4) Définir le salaire brut (ici, hypothèse simple : salaire_moyen).
            BigDecimal salaireBrut = e.getSalaireMoyen();

            // 5) Définir le salaire net (hypothèse : pas de charges => net = brut).
            BigDecimal salaireNet = salaireBrut;

            // 6) Créer un bulletin de paie et le persister.
            BulletinPaie bp = new BulletinPaie();
            bp.setEmploye(e);
            bp.setPeriode(periode);
            bp.setSalaireJournalier(salaireJournalier);
            bp.setSalaireBrut(salaireBrut);
            bp.setSalaireNet(salaireNet);

            // 7) Sauvegarder le bulletin
            bulletinPaieRepository.save(bp);
        }



}

