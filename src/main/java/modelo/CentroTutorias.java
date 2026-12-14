package modelo;

import java.util.ArrayList;

/**
 * Clase contenedora del sistema: implemente aqui la logica.
 * Use ArrayList para guardar los objetos. Cree en el paquete modelo las demas clases que necesite.
 * NO cambie el nombre ni los parametros de estos metodos: el controlador los usa tal cual.
 */
public class CentroTutorias {
 
    private ArrayList<Tutor> tutores;
    int consecutivo;

    public CentroTutorias() {
        this.tutores = new ArrayList<>();
        this.consecutivo = consecutivo;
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
    private Tutoria buscarTutoriaVigente(String codigoE, String nomMateria)
    {
        for (Tutor t: tutores)
        {
            for (Tutoria tt: t.getTutorias())
            {
                if(tt.estaVigente() && tt.getCodigoE().equals(codigoE) && tt.getNomMateria().equals(nomMateria))  
                {
                    return tt;
                }
            }
        }
        return null;
    }
    private Tutor buscarMejorTutor(String nomMateria, String franja)
    {
        Tutor mejor = null;
        for(Tutor t: tutores)
        {
            if (t.getEstado().equals("ACTIVO") && t.getMateria().equals(nomMateria) && t.getFranja().equals(franja) && t.tieneCupo())
            {
                if(mejor == null || t.getTutorias().size()<mejor.getTutorias().size())
                {
                    mejor = t;
                }
                        
            }
    
        }
        return mejor; 
    }
    private void asignarTutoria(Tutoria t)
    {
        Tutor tut = buscarMejorTutor(t.getNomMateria(), t.getFranjaE());
        if (tut!=null)
        {
            tut.getTutorias().add(t);
        }
        if (tut == null)
        {
            t.setEstadoT("PENDIENTE");
        }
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
        if (semestre<1 || semestre>10)
        {
            return "ERROR, semestre invalido, va de 1 a 10";
        }
        if (nombre.equals("FISICA") && semestre<2)
        {
            return "ERROR, fisica solo atiende de segundo semestre para arriba";
        }
        if (buscarTutoriaVigente(nombre, materia) != null)
        {
            return "ERROR, el estudiante ya tiene una tutoria en la materia";
        }
        Tutoria t = new Tutoria(nombre, nombre, semestre, materia, franja);
        Tutor tut = buscarMejorTutor(t.getNomMateria(), t.getFranjaE());
        if (tut==null)
        {
            return "ERROR, no hay tutores para esta tutoria";
        }
        if (tut != null)
        {
            t.setEstadoT("PROGRAMADA");
            tut.getTutorias().add(t);
            consecutivo++;
        }
      return "La tutoria del estudiante " + t.getCodigoE() + " fue asignada a la tutoria con el codigo " + tut.getCodigo();
    }
    // RF3. Ausencia de tutor - boton "Registrar ausencia"
    public String registrarAusencia(String codigo) {
       if (codigo.trim().isEmpty())
       {
           return "ERROR, el codigo esta vacio";
       }
       Tutor t = buscarTutor(codigo);
       if (buscarTutor(codigo) == null)
       {
           return "ERROR, el tutor NO existe";
       }
       if (!t.getEstado().equals("ACTIVO"))
       {
           return "ERROR, el tutor ya esta ausente";
       }
     ArrayList<Tutor> copia = new ArrayList<>();
     return "e";
    }
}
