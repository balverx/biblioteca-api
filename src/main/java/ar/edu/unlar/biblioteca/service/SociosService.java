package ar.edu.unlar.biblioteca.service;

import java.util.ArrayList;
import java.util.HashSet;

import org.springframework.stereotype.Service;

import ar.edu.unlar.biblioteca.model.Socio;
import ar.edu.unlar.biblioteca.dto.SocioResponse;
import ar.edu.unlar.biblioteca.dto.DepuracionResponse;

@Service
public class SociosService {

    private ArrayList<Socio> socios = new ArrayList<>();

    public SociosService() {

        Socio socio1 = new Socio("40111222", "Santiago");
        Socio socio2 = new Socio("41333444", "Juan");
        Socio socio3 = new Socio("40111222", "Santiago");
        Socio socio4 = new Socio("42555666", "Pedro");
        Socio socio5 = new Socio("41333444", "Juan");
        Socio socio6 = new Socio("43777888", "Lucas");

        socios.add(socio1);
        socios.add(socio2);
        socios.add(socio3);
        socios.add(socio4);
        socios.add(socio5);
        socios.add(socio6);
    }

    public ArrayList<SocioResponse> listarSocios(){

        ArrayList<SocioResponse> respuesta = new ArrayList<>();

        for (Socio socio : socios) {

            SocioResponse respuestaSocios = new SocioResponse(socio.getDni(), socio.getNombre());

            respuesta.add(respuestaSocios);
            
        }

        return respuesta;


    }

    public SocioResponse registrarSocio(String dni, String nombre) {

        Socio nuevoSocio = new Socio(dni, nombre);

        socios.add(nuevoSocio);

        SocioResponse respuesta = new SocioResponse(nuevoSocio.getDni(), nuevoSocio.getNombre());

        return respuesta;


    }

    public DepuracionResponse depurarDuplicados(){

        int cantidadOriginal = socios.size();

        HashSet<String> dnisUnicos = new HashSet<>();
        ArrayList<Socio> sociosDepurados = new ArrayList<>();

        for (Socio socio : socios) {
            
            if (dnisUnicos.add(socio.getDni())){

                sociosDepurados.add(socio);
                
            }
        }

        socios = sociosDepurados;

        int cantidadFinal = socios.size();

        int duplicadosEliminados = cantidadOriginal - cantidadFinal;

        DepuracionResponse respuesta = new DepuracionResponse(cantidadOriginal, cantidadFinal, duplicadosEliminados);

        return respuesta;

        
    }




}
