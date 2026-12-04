package sn.edu.ept.milia.ScolariteApi.init;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.entities.Genre;
import sn.edu.ept.milia.ScolariteApi.repositories.EtudiantRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Slf4j
@Order(4)
@Profile({"dev", "test"})
@RequiredArgsConstructor
@Component
public class InitEtudiant implements CommandLineRunner {
    @Value("${tests.nbEtudiants}")
    private Integer nbEtudiantsToCreate;

    private final EtudiantRepository etudiantRepository;

    @Override
    public void run(String... args) throws Exception {
        log.debug("Début initialisation des étudiants");

        long nbEtudiants=etudiantRepository.count();
        log.info("le nombre d'etudiants en base est : {}", nbEtudiants);
        if(nbEtudiants==0) {
            log.warn("Pas d'étudiant en base de données");
            log.warn("Début creation automatique de {} étudiants",nbEtudiantsToCreate);
        }else{
            log.warn("Il existe deja des etudiant en base, pas d'initialisation");
        }
    }
}
