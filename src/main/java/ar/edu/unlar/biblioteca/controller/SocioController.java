package ar.edu.unlar.biblioteca.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.ArrayList;

import jakarta.validation.Valid;

import ar.edu.unlar.biblioteca.service.SociosService;
import ar.edu.unlar.biblioteca.dto.SocioRequest;
import ar.edu.unlar.biblioteca.dto.SocioResponse;
import ar.edu.unlar.biblioteca.dto.DepuracionResponse;



@RestController
@RequestMapping ("/api/socios")
public class SocioController {

    private SociosService sociosService;

    public SocioController (SociosService sociosService){

        this.sociosService = sociosService;
    }
    
    @GetMapping("/todos")
    public ArrayList<SocioResponse> listarSocios() {
        
        return sociosService.listarSocios();
    }

    @PostMapping("/registrar")
    public SocioResponse registrarSocio(@Valid @RequestBody SocioRequest request) {
        
        return sociosService.registrarSocio(request.dni() , request.nombre());

    }
    
    
    @PostMapping("/depurar-duplicados")
    public DepuracionResponse depurarDuplicados() {
        
        return sociosService.depurarDuplicados();
    }
    

    
}
