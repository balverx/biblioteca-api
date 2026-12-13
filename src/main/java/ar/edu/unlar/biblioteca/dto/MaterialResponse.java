package ar.edu.unlar.biblioteca.dto;

public record MaterialResponse(
    String codigo,
    String titulo,
    boolean disponible
) {}
