package com.josamuna.projects.database;

public class Connexion {
	private String serveur;
	private String database;
	private String user;
	private String password;
	private int port;

	public Connexion() {
	}

	public Connexion(String serveur, String database, String user, String password, int port) {
		this.serveur = serveur;
		this.database = database;
		this.user = user;
		this.password = password;
		this.port = port;
	}

	public String getServeur() {
		return serveur;
	}

	public void setServeur(String serveur) {
		this.serveur = serveur;
	}

	public String getDatabase() {
		return database;
	}

	public void setDatabase(String database) {
		this.database = database;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public int getPort() {
		return port;
	}

	public void setPort(int port) {
//		if(this.port < 0) {
//			throw new IllegalArgumentException("Numéro de port invalide");
//		}
		
		this.port = port;
	}

}
