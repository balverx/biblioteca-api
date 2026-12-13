package ar.edu.unlar.biblioteca.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/biblioteca")
public class BibliotecaController {


    @GetMapping("/hola")
    public String saludar() {

        return "Bienvenido a nuestra biblioteca";

    }

    @GetMapping("/saludo")
    public String saludoPersonalizado(@RequestParam("nombre") String nombre) {

    return "Bienvenido " + nombre;

    }

    @GetMapping("/material/{codigo}")
    public String buscarMaterial(@PathVariable("codigo") String codigo) {

        return "Material Buscado : " + codigo;
    }

    @PostMapping("/mensaje")
    public String recibirMensaje(@RequestBody String mensaje) {

    return "Mensaje recibido: " + mensaje;

    }
    

}