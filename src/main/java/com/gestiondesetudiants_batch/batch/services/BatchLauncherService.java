package com.gestiondesetudiants_batch.batch.services;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.stereotype.Service;

// @Service indique a Spring que cette classe contient de la logique metier
// et qu'elle doit etre geree automatiquement par le contexte Spring (creation, injection, cycle de vie)
// Cette classe sert d'intermediaire entre l'interface Swing et le Job Spring Batch :
// Swing n'a pas a savoir comment Spring Batch fonctionne en detail, il appelle juste lancerJob()
@Service
public class BatchLauncherService {

    // JobLauncher est l'objet fourni par Spring Batch qui sait comment demarrer un Job
    // On ne le construit jamais nous-memes, Spring Boot le configure automatiquement
    private final JobLauncher jobLauncher;

    // etudiantJob est le Job qu'on a assemble dans EtudiantJobConfig (Reader + Processor + Writer)
    // Spring va automatiquement trouver le bean @Bean nomme "etudiantJob" et l'injecter ici
    private final Job etudiantJob;

    // Constructeur utilise par Spring pour l'injection de dependances
    public BatchLauncherService(JobLauncher jobLauncher, Job etudiantJob) {
        this.jobLauncher = jobLauncher;
        this.etudiantJob = etudiantJob;
    }

    // Methode appelee depuis Swing pour declencher manuellement le traitement Batch
    public void lancerJob() throws Exception {

        // Ajoute un parametre unique (timestamp) pour que chaque lancement soit considere
        // comme une nouvelle execution distincte par Spring Batch, et eviter l'erreur
        // JobInstanceAlreadyCompleteException si on relance avec exactement les memes parametres
        JobParameters parametres = new JobParametersBuilder()
                .addLong("timestamp", System.currentTimeMillis())
                .toJobParameters();

        // Demarre reellement le Job : lit le CSV, transforme, puis enregistre en base par paquets de 10
        jobLauncher.run(etudiantJob, parametres);
    }
}