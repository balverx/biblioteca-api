package ar.edu.unlar.biblioteca.model;

import ar.edu.unlar.biblioteca.exception.MaterialNoDisponibleException;
import ar.edu.unlar.biblioteca.exception.MaterialNoPrestadoException;

public abstract class Material implements Prestable {

    private String titulo;
    private String codigo;
    private boolean disponible;


    public Material (String titulo, String codigo, boolean disponible){

        this.titulo = titulo;
        this.codigo = codigo;
        this.disponible = disponible;
    }

    public void mostrarInformacion(){

        System.out.println("Titulo: " + titulo);
        System.out.println("Codigo: " + codigo);
        System.out.println("Disponible: " + disponible);

    }

    //getters

    public String getTitulo(){

        return titulo;

    }

    public String getCodigo(){

        return codigo;
    }

    public boolean isDisponible(){

        return disponible;

    }

    //setters

    public void setTitulo (String titulo){

        this.titulo = titulo;
    }

    public  void setCodigo (String codigo){

        this.codigo = codigo;
    }

    // prestar y devolver

    @Override
    public void prestar() {

        if (disponible == false) {

            throw new MaterialNoDisponibleException("El material ya está prestado");

        }

        disponible = false;

    }

    @Override
    public void devolver() {

        if (disponible == true) {

            throw new MaterialNoPrestadoException("El Material no está prestado");
            
        }

        disponible = true;

    }

    public abstract void mostrarTipo();

}