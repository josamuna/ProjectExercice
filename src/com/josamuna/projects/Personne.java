package com.josamuna.projects;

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
	public int nouveau() {
		return 0;
	}

	@Override
	public int enregistrer(IPersonne personne) {
		return 0;
	}

	@Override
	public int supprimer(int id) {
		return 0;
	}

	@Override
	public IPersonne getPersonne(int id) {
		return null;
	}

}
