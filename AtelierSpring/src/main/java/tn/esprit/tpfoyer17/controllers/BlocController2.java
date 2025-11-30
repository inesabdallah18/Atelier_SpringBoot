package tn.esprit.tpfoyer17.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer17.entities.Bloc;
import tn.esprit.tpfoyer17.services.interfaces.IBlocService2;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Bloc")
public class BlocController2 {
    IBlocService2 iBlocService2;

    @GetMapping("/getAllBlocs")
    public List<Bloc> retrieveBlocs() {
        return iBlocService2.retrieveBlocs();
    }

    public Bloc updateBloc(Bloc bloc) {
        return iBlocService2.updateBloc(bloc);
    }

    @PostMapping("/addBloc")
    public Bloc addBloc(@RequestBody Bloc bloc) {
        return iBlocService2.addBloc(bloc);
    }
@GetMapping("/getById/{idBloc}")
    public Bloc retrieveBloc(@PathVariable long idBloc) {
        return iBlocService2.retrieveBloc(idBloc);
    }

    public void removeBloc(long idBloc) {
        iBlocService2.removeBloc(idBloc);
    }


}
