
package ar.edu.unlar.biblioteca.model;

public class Libro extends Material {

    private String autor;

    public Libro (String titulo, String codigo, boolean disponible, String autor){

        super(titulo, codigo, disponible);
        this.autor = autor;
    }

    //getter

    public String getAutor(){

        return autor;

    }

    public void setAutor(String autor){

        this.autor = autor;

    }

    @Override
    public void mostrarInformacion() {

    super.mostrarInformacion();

    System.out.println("Autor: " + autor);


    }

    @Override
    public void mostrarTipo(){

        System.out.println("Tipo de Material: Libro");

    }
    
}
