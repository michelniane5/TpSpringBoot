package sn.edu.ept.milia.ScolariteApi.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.services.EtudiantService;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping("/etudiants")
public class EtudiantContoller {

    private final EtudiantService etudiantService;

    @GetMapping
    public List<Etudiant> getAll(){
        return etudiantService.getAllEtudiants();
    }

    @GetMapping("/{id}")
    public Etudiant getById(@PathVariable Integer id){
        Optional<Etudiant> res=etudiantService.findById(id);
        if(res.isPresent()){
            Etudiant etudiant=res.get();
            return  etudiant;
        }
        return null;
    }
}
