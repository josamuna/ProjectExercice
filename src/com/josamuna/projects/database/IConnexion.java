package com.josamuna.projects.database;

import java.sql.Connection;
import java.sql.SQLException;

public interface IConnexion {
	Connection getConnection() throws ClassNotFoundException, SQLException;
}
