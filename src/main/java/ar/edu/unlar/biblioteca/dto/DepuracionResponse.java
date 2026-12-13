package ar.edu.unlar.biblioteca.dto;

public record DepuracionResponse(

    int cantidadOriginal,
    int cantidadFinal,
    int duplicadosEliminados
) {
}