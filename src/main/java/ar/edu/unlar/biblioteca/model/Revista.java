package ar.edu.unlar.biblioteca.model;

public class Revista extends Material{

    private int numeroDeEdicion;

    public Revista(String titulo, String codigo, boolean disponible, int numeroDeEdicion){

        super(titulo, codigo, disponible);
        this.numeroDeEdicion = numeroDeEdicion;

    }

    //Getter

    public int getNumeroDeEdicion(){

        return numeroDeEdicion;

    }

    //setter

    public void setNumeroDeEdicion(int numeroDeEdicion){

         if (numeroDeEdicion > 0) {
            
            this.numeroDeEdicion = numeroDeEdicion;

        } else {
            System.out.println("Error: numero de edicion invalido");
        }

    }

    @Override
    public void mostrarInformacion(){

        super.mostrarInformacion();
        System.out.println("Edición: " + numeroDeEdicion); 
    }

    @Override
    public void mostrarTipo(){
        System.out.println("Tipo de Material: Revista");
    }

    



}


 