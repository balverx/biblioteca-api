package ar.edu.unlar.biblioteca.dto;
import jakarta.validation.constraints.NotBlank;

public record SocioRequest(

    @NotBlank(message = "El nombre es obligatorio")

    String nombre,

    @NotBlank(message = "El Dni es obligatorio")

    String dni
    
) {
}
