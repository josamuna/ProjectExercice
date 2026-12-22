-- DROP DATABASE personnedb;
CREATE DATABASE personnedb;

USE personnedb;

-- Table personne
CREATE TABLE personne (
	id INTEGER,
	firstName VARCHAR(100) NOT NULL,
	lastName VARCHAR(100) NOT NULL,
	CONSTRAINT pk_id PRIMARY KEY(id),
	CONSTRAINT uk_nom UNIQUE(firstName, lastName)
);

SELECT id, firstName, lastName FROM personne;
