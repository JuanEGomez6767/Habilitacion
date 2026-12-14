package modelo;

import java.util.ArrayList;

/**
 * Clase contenedora del sistema: implemente aqui la logica.
 * Use ArrayList para guardar los objetos. Cree en el paquete modelo las demas clases que necesite.
 * NO cambie el nombre ni los parametros de estos metodos: el controlador los usa tal cual.
 */
public class CentroTutorias {
 
    private ArrayList<Tutor> tutores;

    public CentroTutorias() {
        this.tutores = new ArrayList<>();
    }
    
    //Metodos auxiliares
   
    private Tutor buscarTutor(String codigo)
    {
        for (Tutor t: tutores)
        {
            if (t.getCodigo().equals(codigo))
            {
                return t;
            }
        }
        return null;
    }
    
    
    
    
    
    
    
    
    
    
    
    // RF1. Tutores - boton "Registrar tutor"
    public String registrarTutor(String codigo, String nombre, String materia, String franja, int cupos) {
       if (codigo.trim().isEmpty())
       {
           return "ERROR, el codigo esta vacio";
       }
       if (nombre.trim().isEmpty())
       {
           return "ERROR, el nombre esta vacio";
       }
       if (cupos<1 || cupos >8)
       {
           return "ERROR, cupo invalido, debe ser de 1 a 8";
       }
       if (buscarTutor(codigo) != null)
       {
           return "ERROR, el tutor ya existe";
       }
       Tutor t = new Tutor(codigo, nombre, materia, franja, cupos);
       tutores.add(t);
       return "El tutor con el codigo " + codigo + " ha sido registrado";
    }
    // RF1. Tutores - boton "Ver estado"
    public String verEstado() {
        return "verEstado: sin implementar";
    }
    // RF2. Agendar tutoria - boton "Agendar tutoria"
    public String agendarTutoria(String codigoEstudiante, String nombre, int semestre, String materia, String franja) {
        if (codigoEstudiante.trim().isEmpty())
        {
            return "ERROR, el codigo esta vacio";
        }
        if (nombre.trim().isEmpty())
        {
            return "ERROR, el nombre esta vacio";
        }
        return "e;";
    }
    // RF3. Ausencia de tutor - boton "Registrar ausencia"
    public String registrarAusencia(String codigo) {
        return "registrarAusencia: sin implementar";
    }
}
