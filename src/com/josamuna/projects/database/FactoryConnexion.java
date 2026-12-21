package com.josamuna.projects.database;

import java.sql.Connection;
import java.sql.SQLException;

public class FactoryConnexion implements IConnexion {
	private static Connection connection = null;
	private static FactoryConnexion instance = null;

	private FactoryConnexion() {
	}

	private String formatConnectionString(Connexion connexion, ConnexionType connexionType) {
		return null;
	}

	@Override
	public Connection getConnection() throws SQLException {
		return null;
	}
}
