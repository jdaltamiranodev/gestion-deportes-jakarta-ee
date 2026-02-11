<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Lista de Equipos</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body>
	<div class="container mt-4">
		<h1 class="mb-4">Gestión de Equipos Deportivos</h1>

		<div class="mb-3">
			<a href="equipos?action=nuevo" class="btn btn-primary">Nuevo
				Equipo</a>
		</div>

		<table class="table table-striped">
			<thead>
				<tr>
					<th>ID</th>
					<th>Nombre</th>
					<th>Fundado</th>
					<th>Deporte</th>
					<th>País</th>
					<th>Acciones</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach items="${equipos}" var="equipo">
					<tr>
						<td>${equipo.id()}</td>
						<td>${equipo.nombreEquipo()}</td>
						<td>${equipo.fundado()}</td>
						<td>${equipo.deporte().nombreDeporte()}</td>
						<td>${equipo.pais().nombrePais()}</td>
						<td><a href="equipos?action=editar&id=${equipo.id()}"
							class="btn btn-sm btn-warning">Editar</a> <a
							href="equipos?action=eliminar&id=${equipo.id()}"
							class="btn btn-sm btn-danger"
							onclick="return confirm('¿Estás seguro de eliminar este equipo?')">Eliminar</a>
						</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
	</div>
</body>
</html>