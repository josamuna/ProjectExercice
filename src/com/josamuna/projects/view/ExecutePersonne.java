package com.josamuna.projects.view;

import java.sql.Connection;
import java.sql.SQLException;

import com.josamuna.projects.database.FactoryConnexion;

public class ExecutePersonne {

	public static void main(String[] args) {
		try {
			Connection connection = FactoryConnexion.getInstance().getConnection();
			System.out.println("======>" + connection.toString());
		} catch (SQLException e) {
			System.out.println("Echec de connexion à la Base des Données, " + e.getMessage());
			e.printStackTrace();
		}

	}

}
