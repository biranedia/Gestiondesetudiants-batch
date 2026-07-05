package com.gestiondesetudiants_batch.batch.services;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Vector;

// Cette classe s'occupe uniquement de l'export des etudiants vers un fichier CSV
public class CsvExportService {

    // Nom du fichier CSV genere, place a la racine du projet
    private static final String CHEMIN_FICHIER = "etudiants.csv";

    // Prend la liste des etudiants (venant du JTable du formulaire) et l'ajoute au fichier CSV
    // Si le fichier n'existe pas encore, il est cree avec l'en-tete
    // Si le fichier existe deja, les nouvelles lignes sont ajoutees a la suite (mode append)
    // sans dupliquer l'en-tete, pour ne pas perdre les etudiants exportes lors des sessions precedentes
    public void exporter(Vector<Vector<Object>> listeEtudiants) throws IOException {

        File fichier = new File(CHEMIN_FICHIER);

        // Verifie si le fichier existe deja AVANT de l'ouvrir en ecriture
        // (l'ouverture avec FileWriter peut creer le fichier, donc ce test doit se faire avant)
        boolean fichierExisteDeja = fichier.exists();

        // Le deuxieme parametre "true" active le mode append : les nouvelles donnees
        // sont ajoutees a la fin du fichier au lieu d'ecraser son contenu existant
        FileWriter writer = new FileWriter(fichier, true);

        // On n'ecrit l'en-tete que si le fichier vient d'etre cree (premiere fois)
        // Sinon on aurait plusieurs lignes d'en-tete melangees avec les donnees dans le fichier
        if (!fichierExisteDeja) {
            writer.write("matricule;nom;prenom;email;specialite\n");
        }

        // Parcourt chaque etudiant de la liste actuelle (en memoire) et l'ajoute au fichier
        for (Vector<Object> ligne : listeEtudiants) {
            String matricule = String.valueOf(ligne.get(0));
            String nom = String.valueOf(ligne.get(1));
            String prenom = String.valueOf(ligne.get(2));
            String email = String.valueOf(ligne.get(3));
            String specialite = String.valueOf(ligne.get(4));

            // Separateur point-virgule entre chaque valeur
            writer.write(matricule + ";" + nom + ";" + prenom + ";" + email + ";" + specialite + "\n");
        }

        // Ferme le fichier pour bien enregistrer les donnees sur le disque
        writer.close();
    }
}