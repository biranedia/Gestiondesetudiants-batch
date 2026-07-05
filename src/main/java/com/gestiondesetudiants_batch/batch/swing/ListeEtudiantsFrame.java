package com.gestiondesetudiants_batch.batch.swing;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.Vector;

public class ListeEtudiantsFrame extends JFrame {

    public ListeEtudiantsFrame(Vector<Vector<Object>> donnees) {
        setTitle("Liste des Etudiants");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        Vector<String> colonnes = new Vector<>();
        colonnes.add("Matricule");
        colonnes.add("Nom");
        colonnes.add("Prenom");
        colonnes.add("Email");
        colonnes.add("Specialite");

        DefaultTableModel modele = new DefaultTableModel(donnees, colonnes);
        JTable table = new JTable(modele);

        add(new JScrollPane(table));
    }
}