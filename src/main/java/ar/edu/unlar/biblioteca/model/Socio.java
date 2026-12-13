package ar.edu.unlar.biblioteca.model;

public class Socio {

    private String dni;
    private String nombre;

     public Socio (String dni, String nombre ){

        this.dni = dni;
        this.nombre = nombre;
    }

    //getter

    public String getDni(){

        return dni;
    }

    public String getNombre(){

        return nombre;
    }
    
}
