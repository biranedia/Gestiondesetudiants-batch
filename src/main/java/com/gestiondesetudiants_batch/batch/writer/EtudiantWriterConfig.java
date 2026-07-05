package com.gestiondesetudiants_batch.batch.writer;

import com.gestiondesetudiants_batch.entity.Etudiant;
import com.gestiondesetudiants_batch.repository.EtudiantRepository;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Cette classe configure l'ecriture des etudiants valides dans la base de donnees
@Configuration
public class EtudiantWriterConfig {

    // Cree le Writer qui enregistre chaque etudiant recu dans la base via le Repository JPA
    @Bean
    public ItemWriter<Etudiant> etudiantWriter(EtudiantRepository etudiantRepository) {

        // Pour chaque paquet d'etudiants recu, on les sauvegarde tous en base
        return etudiants -> {
            for (Etudiant etudiant : etudiants) {
                etudiantRepository.save(etudiant);
            }
        };
    }
}