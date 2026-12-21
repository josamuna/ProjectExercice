package com.josamuna.projects;

public interface IPersonne {
	int nouveau();
	int enregistrer(IPersonne personne);
	int supprimer(int id);
	IPersonne getPersonne(int id);
	@Override
	String toString();
}
