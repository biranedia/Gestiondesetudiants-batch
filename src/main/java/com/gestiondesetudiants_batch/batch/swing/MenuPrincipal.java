package com.gestiondesetudiants_batch.batch.swing;

import javax.swing.*;
import java.awt.*;

// Fenetre d'accueil : menu principal de l'application
public class MenuPrincipal extends JFrame {

    private JButton boutonFormulaire;
    private JButton boutonListe;

    public MenuPrincipal() {
        setTitle("Gestion des Etudiants - Menu Principal");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComposants();

        setLayout(new BorderLayout());
        add(creerPanelMenu(), BorderLayout.CENTER);
    }

    private void initComposants() {
        boutonFormulaire = new JButton("Ajouter un etudiant");
        boutonListe = new JButton("Voir la liste des etudiants");

        // Redirige vers la fenetre du formulaire quand on clique dessus
        boutonFormulaire.addActionListener(e -> ouvrirFormulaire());

        // Redirige vers la fenetre de liste quand on clique dessus
        boutonListe.addActionListener(e -> ouvrirListe());
    }

    private JPanel creerPanelMenu() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        panel.add(boutonFormulaire);
        panel.add(boutonListe);

        return panel;
    }

    // Ouvre la fenetre du formulaire d'ajout, et ferme le menu principal
    private void ouvrirFormulaire() {
        EtudiantFormulaire formulaire = new EtudiantFormulaire();
        formulaire.setVisible(true);
        this.dispose();
    }

    // Ouvre directement la fenetre liste, avec une liste vide au depart
    // car aucun etudiant n'a encore ete saisi depuis ce menu
    private void ouvrirListe() {
        ListeEtudiantsFrame listeFrame = new ListeEtudiantsFrame(new java.util.Vector<>());
        listeFrame.setVisible(true);
        this.dispose();
    }
}