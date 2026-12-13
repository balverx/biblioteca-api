package ar.edu.unlar.biblioteca.controller;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import ar.edu.unlar.biblioteca.service.MaterialService;
import ar.edu.unlar.biblioteca.dto.MaterialResponse;
import ar.edu.unlar.biblioteca.dto.MaterialRequest;
import ar.edu.unlar.biblioteca.dto.MaterialResumenResponse;
import org.springframework.web.bind.annotation.PostMapping;
import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/materiales")
public class MaterialController {

    private MaterialService materialService;

    public MaterialController(MaterialService materialService) {

        this.materialService = materialService;

    }

    @GetMapping("/disponibles")
    public ArrayList<MaterialResponse> listarDisponibles() {

        return materialService.listarDisponibles();

    }

    @GetMapping("/todos")
    public ArrayList<MaterialResumenResponse> listarTodos() {

        return materialService.listarTodos();
    }
    

    @GetMapping("/cantidad")
    public int contarMateriales() {

        return materialService.contarMateriales();

    }

    @GetMapping("/buscar/{codigo}")
    public String buscarMaterial(@PathVariable("codigo") String codigo) {
       
        return materialService.buscarMaterial(codigo);

    }

    @PostMapping("/consultar")
    public String consultarMaterial(@Valid @RequestBody MaterialRequest request) {

        return materialService.buscarMaterial(request.codigo());

    }

    @PostMapping("/prestar")
    public MaterialResponse prestarMaterial(@Valid @RequestBody MaterialRequest request) {

        return materialService.prestarMaterial(request.codigo());
    }

    @PostMapping("/devolver")
    public MaterialResponse devolverMaterial(@Valid @RequestBody MaterialRequest request) {

        return materialService.devolverMaterial(request.codigo());
    }
    


}