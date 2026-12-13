package ar.edu.unlar.biblioteca.dto;

import jakarta.validation.constraints.NotBlank;

public record MaterialRequest(

    @NotBlank(message = "El codigo es obligatorio")
    String codigo

) {}