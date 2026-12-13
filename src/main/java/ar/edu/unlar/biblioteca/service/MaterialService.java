package ar.edu.unlar.biblioteca.service;

import java.util.HashMap;
import java.util.ArrayList;

import ar.edu.unlar.biblioteca.dto.MaterialResponse;
import ar.edu.unlar.biblioteca.model.Material;
import ar.edu.unlar.biblioteca.model.Libro;
import ar.edu.unlar.biblioteca.model.Revista;
import ar.edu.unlar.biblioteca.dto.MaterialResumenResponse;
import ar.edu.unlar.biblioteca.exception.MaterialNoEncontradoException;


import org.springframework.stereotype.Service;

@Service
public class MaterialService {

    private HashMap<String, Material> materiales = new HashMap<>();

    public MaterialService() {

        Material libro1 = new Libro("El Principito", "L001", true, "Antoine de Saint-Exupéry");

        Material libro2 = new Libro("Harry Potter", "L002", true, "J. K. Rowling");

        Material revista1 = new Revista("Forbes", "R001", true, 20);

        Material revista2 = new Revista("National Geographic", "R002", true, 45);

        materiales.put(libro1.getCodigo(), libro1);
        materiales.put(libro2.getCodigo(), libro2);
        materiales.put(revista1.getCodigo(), revista1);
        materiales.put(revista2.getCodigo(), revista2);

    }

   public ArrayList<MaterialResponse> listarDisponibles() {

        ArrayList<MaterialResponse> disponibles = new ArrayList<>();

        for (Material material : materiales.values()) {

            if (material.isDisponible()) {

            MaterialResponse respuesta = new MaterialResponse( material.getCodigo(), material.getTitulo(), material.isDisponible());

            disponibles.add(respuesta);

            }
        }

        return disponibles;
    
    }

    public ArrayList<MaterialResumenResponse> listarTodos(){

        ArrayList <MaterialResumenResponse> todos = new ArrayList<>();

        for (Material material : materiales.values()) {
            
            MaterialResumenResponse respuestaTodos = new MaterialResumenResponse ( material.getCodigo(), material.getTitulo());

            todos.add(respuestaTodos);

        }

        return todos;


    }

    public int contarMateriales() {

        return materiales.size();

    }

    

   public String buscarMaterial(String codigo) {

        if (materiales.containsKey(codigo)) {

            Material recuperado = materiales.get(codigo);

            return recuperado.getTitulo();

        } else {

            throw new MaterialNoEncontradoException("Material no encontrado");
        }
    }

    public MaterialResponse prestarMaterial(String codigo) {

        if (materiales.containsKey(codigo) == false) {

            throw new MaterialNoEncontradoException( "Material no encontrado");
        }

        Material recuperado = materiales.get(codigo);

        recuperado.prestar();

        MaterialResponse respuesta = new MaterialResponse(
            recuperado.getCodigo(),
            recuperado.getTitulo(),
            recuperado.isDisponible()
        );

        return respuesta;
    }

    public MaterialResponse devolverMaterial(String codigo) {

        if (materiales.containsKey(codigo) == false) {

            throw new MaterialNoEncontradoException( "Material no encontrado");
        }

        Material recuperado = materiales.get(codigo);

        recuperado.devolver();

        MaterialResponse respuesta = new MaterialResponse(
            recuperado.getCodigo(),
            recuperado.getTitulo(),
            recuperado.isDisponible()
        );

        return respuesta;
    }
}
