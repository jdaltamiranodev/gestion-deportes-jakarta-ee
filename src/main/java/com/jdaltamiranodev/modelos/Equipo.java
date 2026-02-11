package com.jdaltamiranodev.modelos;

public record Equipo(Long id, String nombreEquipo, Integer fundado, Long deporteId, Long paisId, Deporte deporte,
		Pais pais) {

}
