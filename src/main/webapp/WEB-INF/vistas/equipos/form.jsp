<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Formulario Equipo</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body>
	<div class="container mt-4">
		<h1 class="mb-4">
			<c:choose>
				<c:when test="${equipo != null}">Editar Equipo</c:when>
				<c:otherwise>Nuevo Equipo</c:otherwise>
			</c:choose>
		</h1>

		<form action="equipos" method="post">
			<input type="hidden" name="action"
				value="${equipo != null ? 'actualizar' : 'insertar'}">
			<c:if test="${equipo != null}">
				<input type="hidden" name="id" value="${equipo.id()}">
			</c:if>

			<div class="mb-3">
				<label for="nombre" class="form-label">Nombre del Equipo</label> <input
					type="text" class="form-control" id="nombre" name="nombre"
					value="${equipo != null ? equipo.nombreEquipo() : ''}" required>
			</div>

			<div class="mb-3">
				<label for="fundado" class="form-label">Año de Fundación</label> <input
					type="number" class="form-control" id="fundado" name="fundado"
					value="${equipo != null ? equipo.fundado() : ''}" required>
			</div>

			<div class="mb-3">
				<label for="deporteId" class="form-label">Deporte</label> <select
					class="form-control" id="deporteId" name="deporteId" required>
					<option value="">Selecciona un deporte</option>
					<c:forEach items="${deportes}" var="deporte">
						<option value="${deporte.id()}"
							${equipo != null && equipo.deporteId() == deporte.id() ? 'selected' : ''}>
							${deporte.nombreDeporte()}</option>
					</c:forEach>
				</select>
			</div>

			<div class="mb-3">
				<label for="paisId" class="form-label">País</label> <select
					class="form-control" id="paisId" name="paisId" required>
					<option value="">Selecciona un país</option>
					<c:forEach items="${paises}" var="pais">
						<option value="${pais.id()}"
							${equipo != null && equipo.paisId() == pais.id() ? 'selected' : ''}>
							${pais.nombrePais()}</option>
					</c:forEach>
				</select>
			</div>

			<div class="mb-3">
				<button type="submit" class="btn btn-success">
					<c:choose>
						<c:when test="${equipo != null}">Actualizar</c:when>
						<c:otherwise>Crear</c:otherwise>
					</c:choose>
				</button>
				<a href="equipos" class="btn btn-secondary">Cancelar</a>
			</div>
		</form>
	</div>
</body>
</html>