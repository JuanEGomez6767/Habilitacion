package app;

import controlador.ControladorTutorias;
import modelo.CentroTutorias;
import vista.VentanaTutorias;

public class Main {
    public static void main(String[] args) {
        CentroTutorias modelo = new CentroTutorias();
        VentanaTutorias vista = new VentanaTutorias();
        ControladorTutorias controlador = new ControladorTutorias(modelo, vista);
        controlador.iniciar();
    }
}
