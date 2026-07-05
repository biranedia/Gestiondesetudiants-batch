package com.gestiondesetudiants_batch.batch.reader;

import com.gestiondesetudiants_batch.entity.Etudiant;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;

// Cette classe configure la lecture du fichier CSV pour Spring Batch
@Configuration
public class EtudiantReaderConfig {

    // Cree et configure le Reader qui va lire le fichier etudiants.csv ligne par ligne
    @Bean
    public FlatFileItemReader<Etudiant> etudiantReader() {

        return new FlatFileItemReaderBuilder<Etudiant>()
                .name("etudiantReader")

                // Chemin du fichier CSV genere par le formulaire Swing
                .resource(new FileSystemResource("etudiants.csv"))

                // Ignore la premiere ligne (l'en-tete : matricule;nom;prenom;email;specialite)
                .linesToSkip(1)

                // Indique que les colonnes sont separees par des points-virgules
                .delimited()
                .delimiter(";")
                .names("matricule", "nom", "prenom", "email", "specialite")

                // Transforme chaque ligne lue en objet Etudiant
                .targetType(Etudiant.class)

                .build();
    }
}