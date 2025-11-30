package tn.esprit.tpfoyer17.services.interfaces;


import tn.esprit.tpfoyer17.entities.Bloc;

import java.util.List;

public interface IBlocService {

    List<Bloc> getBlocByNomUniversite(String nom);

    List<Bloc> getByUnivNom(String nom);

    List<Bloc> getBlocByAdresseUnive(String addr);

    List<Bloc> getBlocByNameUniv(String nom);
    List<Bloc> retrieveBlocs();
    Bloc updateBloc (Bloc bloc);
    Bloc addBloc (Bloc bloc);
    Bloc retrieveBloc (long idBloc);
    void removeBloc (long idBloc);

    List<Bloc> findByFoyerIdFoyer(long idFoyer);
    Bloc findByChambresIdChambre(Long idChambre);


}
