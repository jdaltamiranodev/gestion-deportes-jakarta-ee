package com.jdaltamiranodev.controladores;

import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.jdaltamiranodev.modelos.Equipo;
import com.jdaltamiranodev.modelos.Deporte;
import com.jdaltamiranodev.modelos.Pais;
import com.jdaltamiranodev.accesodatos.EquipoCrud;
import com.jdaltamiranodev.accesodatos.DeporteCrud;
import com.jdaltamiranodev.accesodatos.PaisCrud;

@WebServlet("/equipos")
public class EquipoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getParameter("action");

		if (action == null) {
			action = "listar";
		}

		switch (action) {
		case "nuevo":
			mostrarFormularioNuevo(request, response);
			break;
		case "insertar":
			insertarEquipo(request, response);
			break;
		case "editar":
			mostrarFormularioEditar(request, response);
			break;
		case "actualizar":
			actualizarEquipo(request, response);
			break;
		case "eliminar":
			eliminarEquipo(request, response);
			break;
		default:
			listarEquipos(request, response);
			break;
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}

	private void listarEquipos(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		ArrayList<Equipo> listaEquipos = EquipoCrud.obtenerTodos();
		request.setAttribute("equipos", listaEquipos);

		RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/vistas/equipos/index.jsp");
		dispatcher.forward(request, response);
	}

	private void mostrarFormularioNuevo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		ArrayList<Deporte> listaDeportes = DeporteCrud.obtenerTodos();
		ArrayList<Pais> listaPaises = PaisCrud.obtenerTodos();

		request.setAttribute("deportes", listaDeportes);
		request.setAttribute("paises", listaPaises);

		RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/vistas/equipos/form.jsp");
		dispatcher.forward(request, response);
	}

	private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Long id = Long.parseLong(request.getParameter("id"));
		Equipo equipo = EquipoCrud.obtenerPorId(id);

		ArrayList<Deporte> listaDeportes = DeporteCrud.obtenerTodos();
		ArrayList<Pais> listaPaises = PaisCrud.obtenerTodos();

		request.setAttribute("equipo", equipo);
		request.setAttribute("deportes", listaDeportes);
		request.setAttribute("paises", listaPaises);

		RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/vistas/equipos/form.jsp");
		dispatcher.forward(request, response);
	}

	private void insertarEquipo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String nombre = request.getParameter("nombre");
		Integer fundado = Integer.parseInt(request.getParameter("fundado"));
		Long deporteId = Long.parseLong(request.getParameter("deporteId"));
		Long paisId = Long.parseLong(request.getParameter("paisId"));

		// Constructor canónico completo como el profesor
		Equipo nuevoEquipo = new Equipo(null, nombre, fundado, deporteId, paisId, null, null);
		EquipoCrud.insertar(nuevoEquipo);

		response.sendRedirect("equipos?action=listar");
	}

	private void actualizarEquipo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Long id = Long.parseLong(request.getParameter("id"));
		String nombre = request.getParameter("nombre");
		Integer fundado = Integer.parseInt(request.getParameter("fundado"));
		Long deporteId = Long.parseLong(request.getParameter("deporteId"));
		Long paisId = Long.parseLong(request.getParameter("paisId"));

		// Constructor canónico completo como el profesor
		Equipo equipo = new Equipo(id, nombre, fundado, deporteId, paisId, null, null);
		EquipoCrud.actualizar(equipo);

		response.sendRedirect("equipos?action=listar");
	}

	private void eliminarEquipo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Long id = Long.parseLong(request.getParameter("id"));
		EquipoCrud.eliminar(id);

		response.sendRedirect("equipos?action=listar");
	}
}