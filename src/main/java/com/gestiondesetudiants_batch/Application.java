package com.gestiondesetudiants_batch;

import com.gestiondesetudiants_batch.batch.swing.MenuPrincipal;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import javax.swing.*;

@SpringBootApplication
public class Application {

	// Cette variable statique garde une reference vers le "contexte" Spring
	// Le contexte Spring, c'est l'endroit ou Spring stocke tous les objets (beans) qu'il gere :
	// le Job, le JobLauncher, les Repository, les Services, etc.
	// On la rend statique et publique pour pouvoir y acceder depuis n'importe quelle fenetre Swing,
	// car Swing n'est pas gere par Spring et n'a donc pas d'injection automatique comme les @Service.
	public static ConfigurableApplicationContext contexteSpring;

	public static void main(String[] args) {
		System.setProperty("java.awt.headless", "false");

		contexteSpring = SpringApplication.run(Application.class, args);

		SwingUtilities.invokeLater(() -> {
			MenuPrincipal menu = new MenuPrincipal();
			menu.setVisible(true);
		});
	}
}