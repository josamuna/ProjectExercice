package com.josamuna.projects.view;

import java.sql.Connection;
import java.sql.SQLException;

import com.josamuna.projects.database.FactoryConnexion;
import com.josamuna.projects.model.IPersonne;
import com.josamuna.projects.model.Personne;

public class ExecutePersonne {

	public static void main(String[] args) {
		// Etablissement de la connexion à la BD
		try {
			Connection connection = FactoryConnexion.getInstance().getConnection();
			System.out.println("======>" + connection.toString());
		} catch (ClassNotFoundException e) {
			System.out.println("Pilote de la Base des Données introuvable, " + e.getMessage());
		} catch (SQLException e) {
			System.out.println("Echec de connexion à la Base des Données, " + e.getMessage());
		} 
//		catch (IllegalArgumentException e) {
//			System.out.println("Echec de connexion à la Base des Données, " + e.getMessage());
//			e.printStackTrace();
//		}
		
		// Insertion dans la BD
		try {
			IPersonne personne1 = new Personne();
//			((Personne)personne1).setId(personne1.nouveau());
			((Personne)personne1).setId(2);
			((Personne)personne1).setFirstName("Janot");
			((Personne)personne1).setLastName("Lebabu");
			personne1.miseAJour(personne1);
			
			IPersonne personne2 = new Personne();
			((Personne)personne2).setId(personne2.nouveau());
			((Personne)personne2).setFirstName("Raphaella");
			((Personne)personne2).setLastName("Sifa");
			personne2.miseAJour(personne2);
		} catch (SQLException e) {
			System.out.println("Echec d'enregistrement, " + e.getMessage());
		} catch (ClassNotFoundException e) {
			System.out.println("Problème de pilote et de connexion à la BD, " + e.getMessage());
		} catch (IllegalArgumentException e) {
			System.out.println("Echec d'enregistrement, " + e.getMessage());
		}


	}

}
