package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.CentroTutorias;
import vista.VentanaTutorias;

/**
 * Controlador. ENTREGADO POR EL DOCENTE: solo debe implementar el metodo leerEntero.
 * Lee los datos de la ventana, llama al modelo y muestra lo que el modelo responde.
 * Si un campo numerico no es un numero, se envia -1 al modelo: el modelo debe rechazarlo.
 */
public class ControladorTutorias implements ActionListener {

    private CentroTutorias modelo;
    private VentanaTutorias vista;

    public ControladorTutorias(CentroTutorias modelo, VentanaTutorias vista) {
        this.modelo = modelo;
        this.vista = vista;
        this.vista.agregarOyente(this);
    }

    public void iniciar() {
        vista.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "REGISTRAR_TUTOR":
                vista.mostrar(modelo.registrarTutor(vista.getCodigo(), vista.getNombre(), vista.getMateria(), vista.getFranja(), leerEntero(vista.getCupos())));
                break;
            case "VER_ESTADO":
                vista.mostrar(modelo.verEstado());
                break;
            case "AGENDAR":
                vista.mostrar(modelo.agendarTutoria(vista.getCodigoEst(), vista.getEstudiante(), leerEntero(vista.getSemestre()), vista.getMatTutoria(), vista.getFranjaTutoria()));
                break;
            case "AUSENCIA":
                vista.mostrar(modelo.registrarAusencia(vista.getCodigoAusencia()));
                break;
        }
    }

    /**
     * IMPLEMENTE ESTE METODO (hace parte de RF1).
     * Convierte el texto de un campo numerico en un entero.
     * - Si el texto esta vacio, retorna -1.
     * - Si algun caracter no es un digito (letras, espacios, signo menos, punto...), retorna -1.
     * - Si todo son digitos, retorna el numero (puede usar Integer.parseInt).
     * Nunca debe lanzar una excepcion: el modelo se encarga de rechazar el -1.
     */
    private int leerEntero(String texto) {
        if (texto.isEmpty())
        {
            return -1;
        }
        for (int i= 0; i<texto.length(); i++)
        {
            if (!Character.isDigit(texto.charAt(i)))
                    {
                        return -1;
                    }
        }
      return Integer.parseInt(texto);
    }

}
