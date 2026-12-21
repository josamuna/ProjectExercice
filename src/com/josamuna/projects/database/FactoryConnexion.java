package com.josamuna.projects.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class FactoryConnexion implements IConnexion {
	private static Connection connection = null;
	private static FactoryConnexion instance = null;

	private FactoryConnexion() {
	}

	private String formatConnectionString(Connexion connexion, ConnexionType connexionType) {
		ConnexionType type = connexionType.MYSQL;
		StringBuilder stringCon = new StringBuilder();

		switch (type) {
		case SQLSERVER:
			return String.format("SQL Server string format", null);
		case POSTGRESQL:
			return String.format("PostGreSQL string format", null);
		case ORACLE:
			return String.format("Oracle string format", null);
		default:
			// "jdbc:mysql://localhost:3306/personDB?user=user&password=password&ServerTimeZone=UTC
			stringCon.append("jdbc:mysql").append("://").append(connexion.getServeur()).append(":")
					.append(connexion.getPort()).append("/").append(connexion.getDatabase()).append("?user=")
					.append(connexion.getUser()).append("&password=").append(connexion.getPassword())
					.append("&ServerTimeZone=UTC");
			return stringCon.toString();
		}
	}
	

	public static FactoryConnexion getInstance() {
		if(instance == null) {
			instance = new FactoryConnexion();
		}
		return instance;
	}

	@Override
	public Connection getConnection() throws SQLException {
		Connexion connexion = new Connexion("localhost", "personnedb", "root", "", 3306); 
		if(connection == null) {
			connection = DriverManager.getConnection(formatConnectionString(connexion, ConnexionType.MYSQL));
		}
		return connection;
	}
}
