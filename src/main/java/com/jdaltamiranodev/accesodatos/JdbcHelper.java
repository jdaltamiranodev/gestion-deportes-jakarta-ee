package com.jdaltamiranodev.accesodatos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class JdbcHelper {
	public static PreparedStatement prepararSql(String sql) throws Exception {
		String url = "jdbc:mysql://localhost:3306/deportes";
		String user = "";
		String pass = "";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection(url, user, pass);
			return con.prepareStatement(sql);

		} catch (Exception e) {
			e.printStackTrace();

			return null;
		}
	}
}
