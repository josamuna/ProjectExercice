package com.josamuna.projects.model;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.josamuna.projects.database.FactoryConnexion;

public class Personne implements IPersonne {
	private int id;
	private String firstName;
	private String lastName;

	public Personne() {
	}

	public Personne(int id, String firstName, String lastName) {
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		if(id <= 0) {
			throw new IllegalArgumentException("ID invalide");
		}
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	@Override
	public int nouveau() throws ClassNotFoundException, SQLException {
		String sqlQuery = "SELECT MAX(id) AS lastID FROM personne";
		int lastID = 0;

		try (PreparedStatement ps = FactoryConnexion.getInstance().getConnection().prepareStatement(sqlQuery)) {
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				lastID = rs.getInt("lastID") + 1;
			}
		}

		return lastID;
	}

	@Override
	public int miseAJour(IPersonne personne) throws IllegalArgumentException, ClassNotFoundException, SQLException {
//		String sqlQuery = "INSERT INTO personne(id,firstName,lastName ) VALUES(?,?,?)";
		String sqlQuery = "INSERT INTO personne(id,firstName,lastName) VALUES (?,?,?)\r\n"
				+ "ON DUPLICATE KEY UPDATE \r\n"
				+ "	firstName=VALUES(firstName),lastName=VALUES(lastName)";
		int result = -1;
		
		try (PreparedStatement ps = FactoryConnexion.getInstance().getConnection().prepareStatement(sqlQuery)) {
			ps.setInt(1, ((Personne)personne).id);
			ps.setString(2, ((Personne)personne).firstName);
			ps.setString(3, ((Personne)personne).lastName);
			result = ps.executeUpdate();
		}
		
		if(result < 0) {
			throw new IllegalArgumentException(String.format("Echec d'enregistrement, retourne %s", result));
		}
		
		System.out.println("Enregistrement effectué.");
		
		return result;
	}

	@Override
	public int supprimer(int id) throws IllegalArgumentException, ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public IPersonne getPersonne(int id) throws IllegalArgumentException, ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		return null;
	}

}
