package tn.esprit.tpfoyer17.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.tpfoyer17.entities.Chambre;
import tn.esprit.tpfoyer17.entities.Reservation;
import tn.esprit.tpfoyer17.entities.Universite;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface UniversiteRepository extends CrudRepository<Universite,Long> {

    Universite findByNomUniversite(String nom);



    Universite findByNomUniversiteLike(String nomu);

   // List<Chambre> findByNomUniversiteLikeAndFoyerBlocsChambres(String nom);

    List<Reservation>
    findByFoyerBlocsChambresReservationsAnneeUniversitaireAndNomUniversite(
            LocalDate anneeUniversite,
                                                                                             String nomUniversite);

}
