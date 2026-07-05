package com.gestiondesetudiants_batch.batch.config;

import com.gestiondesetudiants_batch.entity.Etudiant;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.batch.infrastructure.item.ItemReader;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

// Cette classe assemble le Reader, le Processor et le Writer en un Job Spring Batch complet
@Configuration
public class EtudiantJobConfig {

    // Definit le Step : une etape qui lit, transforme et ecrit les etudiants
    // Le type de retour est Step (pas StepBuilder), car .build() convertit le builder en Step
    @Bean
    public Step etudiantStep(JobRepository jobRepository,
                             PlatformTransactionManager transactionManager,
                             ItemReader<Etudiant> etudiantReader,
                             ItemProcessor<Etudiant, Etudiant> etudiantProcessor,
                             ItemWriter<Etudiant> etudiantWriter) {

        return new StepBuilder("etudiantStep", jobRepository)
                // <Etudiant, Etudiant> : type lu, type ecrit
                // 10 : taille du paquet (chunk) traite avant d'ecrire en base
                .<Etudiant, Etudiant>chunk(10, transactionManager)
                .reader(etudiantReader)
                .processor(etudiantProcessor)
                .writer(etudiantWriter)
                .build();
    }

    // Definit le Job : l'ensemble du traitement, compose ici d'un seul Step
    // Le type de retour est Job (pas JobBuilder), car .build() convertit le builder en Job
    // etudiantStep est ici un parametre de type Step (deja construit par la methode juste au-dessus)
    // et non un appel de methode
    @Bean
    public Job etudiantJob(JobRepository jobRepository, Step etudiantStep) {

        return new JobBuilder("etudiantJob", jobRepository)
                .start(etudiantStep)
                .build();
    }
}