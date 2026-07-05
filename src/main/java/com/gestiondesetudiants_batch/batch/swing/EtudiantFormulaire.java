package com.gestiondesetudiants_batch.batch.swing;

import javax.swing.*;
import java.awt.*;
import java.util.Vector;

import com.gestiondesetudiants_batch.Application;
import com.gestiondesetudiants_batch.batch.services.BatchLauncherService;
import com.gestiondesetudiants_batch.batch.services.CsvExportService;
import java.io.IOException;

public class EtudiantFormulaire extends JFrame {

    private JTextField champMatricule;
    private JTextField champNom;
    private JTextField champPrenom;
    private JTextField champEmail;
    private JTextField champSpecialite;
    private JButton boutonAjouter;
    private JButton boutonVoirListe;
    // Bouton qui declenche l'export vers le fichier CSV
    private JButton boutonExporter;

    // Service qui contient la logique d'export CSV
    private CsvExportService csvExportService;

    private Vector<Vector<Object>> listeEtudiants;

    // Bouton qui declenche le traitement Batch (lecture CSV -> ecriture en base MySQL)
    private JButton boutonLancerBatch;

    // Service qui contient la logique pour demarrer le Job Spring Batch
    private BatchLauncherService batchLauncherService;

    public EtudiantFormulaire() {
        setTitle("Ajout d'un Etudiant");
        setSize(500, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        listeEtudiants = new Vector<>();

        initFormulaire();

        setLayout(new BorderLayout());
        add(creerPanelFormulaire(), BorderLayout.CENTER);
    }

    private void initFormulaire() {
        champMatricule = new JTextField(10);
        champNom = new JTextField(10);
        champPrenom = new JTextField(10);
        champEmail = new JTextField(10);
        champSpecialite = new JTextField(10);
        boutonAjouter = new JButton("Ajouter");
        boutonVoirListe = new JButton("Voir la liste");

        boutonAjouter.addActionListener(e -> ajouterEtudiant());
        boutonVoirListe.addActionListener(e -> ouvrirListe());

        // Creation du bouton d'export
        boutonExporter = new JButton("Exporter en CSV");

// Creation du service d'export CSV
        csvExportService = new CsvExportService();

// Action declenchee quand on clique sur le bouton
        boutonExporter.addActionListener(e -> exporterCsv());

        // Creation du bouton de lancement du Job Batch
        boutonLancerBatch = new JButton("Lancer le traitement Batch");

// Recupere le service BatchLauncherService depuis le contexte Spring
// On ne peut pas faire "new BatchLauncherService()" directement car ce service
// a besoin du JobLauncher et du Job, qui sont geres et injectes par Spring
// Application.contexteSpring donne acces a tous les beans Spring depuis Swing
        batchLauncherService = Application.contexteSpring.getBean(BatchLauncherService.class);

// Action declenchee quand on clique sur le bouton
        boutonLancerBatch.addActionListener(e -> lancerTraitementBatch());
    }

    private JPanel creerPanelFormulaire() {
        JPanel panelChamps = new JPanel(new GridLayout(2, 6, 5, 5));

        panelChamps.add(new JLabel("Matricule"));
        panelChamps.add(new JLabel("Nom"));
        panelChamps.add(new JLabel("Prenom"));
        panelChamps.add(new JLabel("Email"));
        panelChamps.add(new JLabel("Specialite"));
        panelChamps.add(new JLabel(""));

        panelChamps.add(champMatricule);
        panelChamps.add(champNom);
        panelChamps.add(champPrenom);
        panelChamps.add(champEmail);
        panelChamps.add(champSpecialite);
        panelChamps.add(boutonAjouter);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(panelChamps, BorderLayout.NORTH);

        JPanel panelBas = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBas.add(boutonVoirListe);
        panelBas.add(boutonExporter);
        panel.add(panelBas, BorderLayout.SOUTH);

        panelBas.add(boutonLancerBatch);

        return panel;
    }

    private void ajouterEtudiant() {
        String matricule = champMatricule.getText().trim();
        String nom = champNom.getText().trim();
        String prenom = champPrenom.getText().trim();
        String email = champEmail.getText().trim();
        String specialite = champSpecialite.getText().trim();

        if (matricule.isEmpty() || nom.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Matricule et Nom sont obligatoires.");
            return;
        }

        Vector<Object> ligne = new Vector<>();
        ligne.add(matricule);
        ligne.add(nom);
        ligne.add(prenom);
        ligne.add(email);
        ligne.add(specialite);
        listeEtudiants.add(ligne);

        champMatricule.setText("");
        champNom.setText("");
        champPrenom.setText("");
        champEmail.setText("");
        champSpecialite.setText("");

        JOptionPane.showMessageDialog(this, "Etudiant ajoute avec succes.");

    }
    // Methode appelee quand on clique sur le bouton "Exporter en CSV"
    // Methode appelee quand on clique sur le bouton "Exporter en CSV"
    private void exporterCsv() {

        // Verifie qu'il y a au moins un etudiant avant d'exporter
        if (listeEtudiants.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Aucun etudiant a exporter.");
            return;
        }

        try {
            // Appelle le service qui ecrit (ajoute) les etudiants dans le fichier CSV
            csvExportService.exporter(listeEtudiants);

            // Vide la liste en memoire une fois l'export reussi
            // Cela evite que les memes etudiants soient reexportes en double
            // si on clique a nouveau sur "Exporter" plus tard dans la meme session
            listeEtudiants.clear();

            JOptionPane.showMessageDialog(this, "Export CSV reussi : etudiants.csv");
        } catch (IOException e) {
            // En cas d'erreur d'ecriture (droits, disque plein, etc.)
            // On ne vide PAS la liste ici : si l'export a echoue, les etudiants
            // doivent rester en memoire pour qu'on puisse reessayer plus tard
            JOptionPane.showMessageDialog(this, "Erreur lors de l'export : " + e.getMessage());
        }
    }

    private void ouvrirListe() {
        ListeEtudiantsFrame fenetreListe = new ListeEtudiantsFrame(listeEtudiants);
        fenetreListe.setVisible(true);
    }

    // Methode appelee quand on clique sur "Lancer le traitement Batch"
    private void lancerTraitementBatch() {
        try {
            // Appelle le service qui demarre le Job Spring Batch
            // (lecture du fichier etudiants.csv, validation, puis enregistrement en base MySQL)
            batchLauncherService.lancerJob();
            JOptionPane.showMessageDialog(this, "Traitement Batch termine : etudiants enregistres en base.");
        } catch (Exception e) {
            // En cas d'erreur (fichier CSV introuvable, donnees invalides, probleme de connexion base, etc.)
            JOptionPane.showMessageDialog(this, "Erreur lors du traitement Batch : " + e.getMessage());
        }
    }
}