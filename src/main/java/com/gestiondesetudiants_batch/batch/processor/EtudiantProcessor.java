package com.gestiondesetudiants_batch.batch.processor;

import com.gestiondesetudiants_batch.entity.Etudiant;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.stereotype.Component;

// Cette classe valide et transforme chaque etudiant avant son enregistrement en base
@Component
public class EtudiantProcessor implements ItemProcessor<Etudiant, Etudiant> {

    // Cette methode est appelee automatiquement par Spring Batch pour chaque etudiant lu
    @Override
    public Etudiant process(Etudiant etudiant) {

        // Verifie que le matricule et le nom sont bien presents
        // Si un etudiant est invalide, on retourne null : Spring Batch l'ignore simplement
        if (etudiant.getMatricule() == null || etudiant.getMatricule().isBlank()) {
            return null;
        }
        if (etudiant.getNom() == null || etudiant.getNom().isBlank()) {
            return null;
        }

        // Met le nom en majuscules pour uniformiser les donnees
        etudiant.setNom(etudiant.getNom().toUpperCase());

        // Met la premiere lettre du prenom en majuscule, le reste en minuscule
        if (etudiant.getPrenom() != null && !etudiant.getPrenom().isBlank()) {
            String prenom = etudiant.getPrenom();
            String prenomFormate = prenom.substring(0, 1).toUpperCase() + prenom.substring(1).toLowerCase();
            etudiant.setPrenom(prenomFormate);
        }

        // Retourne l'etudiant transforme, qui sera envoye au Writer
        return etudiant;
    }
}