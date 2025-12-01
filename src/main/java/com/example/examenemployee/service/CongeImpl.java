package com.example.examenemployee.service;

import com.example.examenemployee.entities.Conge;
import com.example.examenemployee.entities.Employe;
import com.example.examenemployee.entities.TypeConge;
import com.example.examenemployee.repositories.CongeRepo;
import com.example.examenemployee.repositories.EmployeRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor

public class CongeImpl implements CongeService {

    private final CongeRepo congeRepo;
    private final EmployeRepo employeRepo;

    @Override
    @Transactional
    public Conge ajouterEtAffecterConge(Conge c, String nom, String prenom) {

        // 1️⃣ Chercher l'employé
        Employe employe = employeRepo.findByNomEAndPrenomE(nom, prenom);
        if (employe == null) {
            throw new RuntimeException("Employé " + nom + " " + prenom + " introuvable.");
        }


        int nouveauSolde = employe.getNbJoursCongeAnnuel() - c.getNbJours();
        if (nouveauSolde < 0) {
            throw new RuntimeException("Solde de congés insuffisant pour " + nom + " " + prenom);
        }

        // 3️⃣ Mettre à jour le solde
        employe.setNbJoursCongeAnnuel(nouveauSolde);

        // 4️⃣ Lier le congé à l’employé
        c.setEmploye(employe);

        // 5️⃣ Sauvegarder les changements
        employeRepo.save(employe);
        return congeRepo.save(c);
    }

    @Override

    public void majCongesMaternite() {

        List<Conge> conges = congeRepo.findByTypeconge(TypeConge.MATERNITE);

        conges.forEach(conge -> {

            conge.getEmploye().setNbJoursCongeAnnuel(conge.getEmploye().getNbJoursCongeAnnuel() + 60 );
        });



        * Interprétation robuste :
     * - À partir du bulletin, on retrouve l’employé.
                * - On compte le nombre de jours de congé ANNUEL pris par cet employé sur l’année de la période du bulletin.
     *   (Tu peux remplacer par "solde de congés restants" si ton modèle stocke un solde sur Employe.)
     */
        @Transactional(readOnly = true)
        public Integer afficherNbConges(Integer idBP) {
            // 1) Charger le bulletin ; 404 si introuvable.
            BulletinPaie bp = bulletinPaieRepository.findById(idBP)
                    .orElseThrow(() -> new EntityNotFoundException("Bulletin de paie introuvable: " + idBP));

            Employe employe = bp.getEmploye();
            if (employe == null) {
                throw new IllegalStateException("Le bulletin n'est associé à aucun employé.");
            }

            // 2) Définir la fenêtre temporelle (année civile du bulletin).
            Year y = Year.of(bp.getPeriode().getYear());
            LocalDate start = y.atDay(1);
            LocalDate end = y.atMonth(12).atEndOfMonth();

            // 3) Compter le nombre TOTAL de jours de congé ANNUEL pris par l’employé dans l’année.
            //    (Si tu stockes des durées en jours dans Conge, utilise SUM. Ici on agrège côté Java.)
            List<Conge> congesAnnuels = congeRepository
                    .findByEmployeIdAndTypeAndDateDebutBetween(
                            employe.getId(), CongeType.ANNUEL, start, end
                    );

            // 4) Additionner le nombre de jours pris (dateFin - dateDebut + 1).
            int totalJours = congesAnnuels.stream()
                    .mapToInt(c -> (int) (c.getDateFin().toEpochDay() - c.getDateDebut().toEpochDay() + 1))
                    .sum();

            // 5) Retourner le total (en jours).
            return totalJours;
        }














    }


//    @Override
//    public Conge ajouterEtAffecterConge(Conge c, String nom, String prenom)
//
//    {
//        if (!employeRepo.existsByNomEAndPrenomE(nom ,prenom )){
//
//            throw new RuntimeException("employee n'existe pas" + nom + prenom);
//    }
//
//         Employe updatedEmploye  = employeRepo.findByNomEAndPrenomE(nom,prenom) ;
//        System.out.println(updatedEmploye);
//
//        updatedEmploye.setNbJoursCongeAnnuel(updatedEmploye.getNbJoursCongeAnnuel()-c.getNbJours());
//
//        c.setEmploye(updatedEmploye) ;
//
//        employeRepo.save(updatedEmploye) ;
//
//
//        return congeRepo.save(c);
//    }
}
