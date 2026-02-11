package com.jdaltamiranodev.accesodatos;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.jdaltamiranodev.modelos.Deporte;

public class DeporteCrud {

	private static final String SQL_SELECT = "SELECT * FROM deportes ORDER BY nombre_deporte";
	private static final String SQL_SELECT_BY_ID = "SELECT * FROM deportes WHERE id = ?";
	private static final String SQL_INSERT = "INSERT INTO deportes (nombre_deporte) VALUES (?)";
	private static final String SQL_UPDATE = "UPDATE deportes SET nombre_deporte = ? WHERE id = ?";
	private static final String SQL_DELETE = "DELETE FROM deportes WHERE id = ?";

	public static ArrayList<Deporte> obtenerTodos() {
		ArrayList<Deporte> deportes = new ArrayList<>();

		try (PreparedStatement pst = JdbcHelper.prepararSql(SQL_SELECT)) {
			ResultSet rs = pst.executeQuery();

			while (rs.next()) {
				deportes.add(new Deporte(rs.getLong("id"), rs.getString("nombre_deporte")));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return deportes;
	}

	public static Deporte obtenerPorId(Long id) {
		try (PreparedStatement pst = JdbcHelper.prepararSql(SQL_SELECT_BY_ID)) {
			pst.setLong(1, id);
			ResultSet rs = pst.executeQuery();

			if (rs.next()) {
				return new Deporte(rs.getLong("id"), rs.getString("nombre_deporte"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}

	public static void insertar(Deporte deporte) {
		try (PreparedStatement pst = JdbcHelper.prepararSql(SQL_INSERT)) {
			pst.setString(1, deporte.nombreDeporte());
			pst.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static boolean actualizar(Deporte deporte) {
		try (PreparedStatement pst = JdbcHelper.prepararSql(SQL_UPDATE)) {
			pst.setString(1, deporte.nombreDeporte());
			pst.setLong(2, deporte.id());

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