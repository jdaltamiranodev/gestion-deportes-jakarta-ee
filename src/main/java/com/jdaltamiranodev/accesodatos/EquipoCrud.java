package com.jdaltamiranodev.accesodatos;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.jdaltamiranodev.modelos.Equipo;
import com.jdaltamiranodev.modelos.Deporte;
import com.jdaltamiranodev.modelos.Pais;

public class EquipoCrud {

	private static final String SQL_SELECT = """
			SELECT e.*, d.nombre_deporte, p.nombre_pais
			FROM equipos e
			JOIN deportes d ON e.deporte_id = d.id
			JOIN paises p ON e.pais_id = p.id
			ORDER BY e.nombre_equipo
			""";

	private static final String SQL_SELECT_BY_ID = """
			SELECT e.*, d.nombre_deporte, p.nombre_pais
			FROM equipos e
			JOIN deportes d ON e.deporte_id = d.id
			JOIN paises p ON e.pais_id = p.id
			WHERE e.id = ?
			""";

	private static final String SQL_INSERT = "INSERT INTO equipos (nombre_equipo, fundado, deporte_id, pais_id) VALUES (?, ?, ?, ?)";
	private static final String SQL_UPDATE = "UPDATE equipos SET nombre_equipo = ?, fundado = ?, deporte_id = ?, pais_id = ? WHERE id = ?";
	private static final String SQL_DELETE = "DELETE FROM equipos WHERE id = ?";

	public static ArrayList<Equipo> obtenerTodos() {
		ArrayList<Equipo> equipos = new ArrayList<>();

		try (PreparedStatement pst = JdbcHelper.prepararSql(SQL_SELECT)) {
			ResultSet rs = pst.executeQuery();

			while (rs.next()) {
				equipos.add(new Equipo(rs.getLong("id"), rs.getString("nombre_equipo"), rs.getInt("fundado"),
						rs.getLong("deporte_id"), rs.getLong("pais_id"),
						new Deporte(rs.getLong("deporte_id"), rs.getString("nombre_deporte")),
						new Pais(rs.getLong("pais_id"), rs.getString("nombre_pais"))));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return equipos;
	}

	public static Equipo obtenerPorId(Long id) {
		try (PreparedStatement pst = JdbcHelper.prepararSql(SQL_SELECT_BY_ID)) {
			pst.setLong(1, id);
			ResultSet rs = pst.executeQuery();

			if (rs.next()) {
				return new Equipo(rs.getLong("id"), rs.getString("nombre_equipo"), rs.getInt("fundado"),
						rs.getLong("deporte_id"), rs.getLong("pais_id"),
						new Deporte(rs.getLong("deporte_id"), rs.getString("nombre_deporte")),
						new Pais(rs.getLong("pais_id"), rs.getString("nombre_pais")));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}

	public static void insertar(Equipo equipo) {
		try (PreparedStatement pst = JdbcHelper.prepararSql(SQL_INSERT)) {
			pst.setString(1, equipo.nombreEquipo());
			pst.setInt(2, equipo.fundado());
			pst.setLong(3, equipo.deporteId());
			pst.setLong(4, equipo.paisId());

			pst.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static boolean actualizar(Equipo equipo) {
		try (PreparedStatement pst = JdbcHelper.prepararSql(SQL_UPDATE)) {
			pst.setString(1, equipo.nombreEquipo());
			pst.setInt(2, equipo.fundado());
			pst.setLong(3, equipo.deporteId());
			pst.setLong(4, equipo.paisId());
			pst.setLong(5, equipo.id());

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