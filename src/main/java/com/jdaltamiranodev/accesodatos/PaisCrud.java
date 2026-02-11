package com.jdaltamiranodev.accesodatos;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.jdaltamiranodev.modelos.Pais;

public class PaisCrud {

	private static final String SQL_SELECT = "SELECT * FROM paises ORDER BY nombre_pais";
	private static final String SQL_SELECT_BY_ID = "SELECT * FROM paises WHERE id = ?";
	private static final String SQL_INSERT = "INSERT INTO paises (nombre_pais) VALUES (?)";
	private static final String SQL_UPDATE = "UPDATE paises SET nombre_pais = ? WHERE id = ?";
	private static final String SQL_DELETE = "DELETE FROM paises WHERE id = ?";

	public static ArrayList<Pais> obtenerTodos() {
		ArrayList<Pais> paises = new ArrayList<>();

		try (PreparedStatement pst = JdbcHelper.prepararSql(SQL_SELECT)) {
			ResultSet rs = pst.executeQuery();

			while (rs.next()) {
				paises.add(new Pais(rs.getLong("id"), rs.getString("nombre_pais")));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return paises;
	}

	public static Pais obtenerPorId(Long id) {
		try (PreparedStatement pst = JdbcHelper.prepararSql(SQL_SELECT_BY_ID)) {
			pst.setLong(1, id);
			ResultSet rs = pst.executeQuery();

			if (rs.next()) {
				return new Pais(rs.getLong("id"), rs.getString("nombre_pais"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}

	public static void insertar(Pais pais) {
		try (PreparedStatement pst = JdbcHelper.prepararSql(SQL_INSERT)) {
			pst.setString(1, pais.nombrePais());
			pst.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static boolean actualizar(Pais pais) {
		try (PreparedStatement pst = JdbcHelper.prepararSql(SQL_UPDATE)) {
			pst.setString(1, pais.nombrePais());
			pst.setLong(2, pais.id());

			return pst.executeUpdate() > 0;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public static boolean eliminar(Long id) {
		try (PreparedStatement pst = JdbcHelper.prepararSql(SQL_DELETE)) {
			pst.setLong(1, id);
			return pst.executeUpdate() > 0;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
}