package com.josamuna.projects.model;

import java.sql.SQLException;

public interface IPersonne {
	int nouveau() throws ClassNotFoundException, SQLException;
	int miseAJour(IPersonne personne) throws IllegalArgumentException, ClassNotFoundException, SQLException;
	int supprimer(int id) throws IllegalArgumentException, ClassNotFoundException, SQLException;
	IPersonne getPersonne(int id) throws IllegalArgumentException, ClassNotFoundException, SQLException;
	@Override
	String toString();
}
