package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Font;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Ventana del sistema. ENTREGADA POR EL DOCENTE: no necesita modificarla.
 * Solo captura datos (getters) y muestra resultados (mostrar).
 */
public class VentanaTutorias extends JFrame {

    private JTextField txtCodigo;
    private JTextField txtNombre;
    private JComboBox<String> cmbMateria;
    private JComboBox<String> cmbFranja;
    private JTextField txtCupos;
    private JButton btnRegistrarTutor;
    private JButton btnVerEstado;
    private JTextField txtCodigoEst;
    private JTextField txtEstudiante;
    private JTextField txtSemestre;
    private JComboBox<String> cmbMatTutoria;
    private JComboBox<String> cmbFranjaTutoria;
    private JButton btnAgendar;
    private JTextField txtCodigoAusencia;
    private JButton btnAusencia;
    private JTextArea areaResultados;

    public VentanaTutorias() {
        setTitle("TUTORIAS UFPS - Asignacion de tutorias (Habilitacion, variante 1)");
        setSize(980, 640);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        txtCodigo = new JTextField();
        txtCodigo.setName("txtCodigo");
        txtNombre = new JTextField();
        txtNombre.setName("txtNombre");
        cmbMateria = new JComboBox<>(new String[]{"CALCULO", "FISICA", "PROGRAMACION"});
        cmbMateria.setName("cmbMateria");
        cmbFranja = new JComboBox<>(new String[]{"MANANA", "TARDE"});
        cmbFranja.setName("cmbFranja");
        txtCupos = new JTextField();
        txtCupos.setName("txtCupos");
        btnRegistrarTutor = new JButton("Registrar tutor");
        btnRegistrarTutor.setActionCommand("REGISTRAR_TUTOR");
        btnVerEstado = new JButton("Ver estado");
        btnVerEstado.setActionCommand("VER_ESTADO");
        txtCodigoEst = new JTextField();
        txtCodigoEst.setName("txtCodigoEst");
        txtEstudiante = new JTextField();
        txtEstudiante.setName("txtEstudiante");
        txtSemestre = new JTextField();
        txtSemestre.setName("txtSemestre");
        cmbMatTutoria = new JComboBox<>(new String[]{"CALCULO", "FISICA", "PROGRAMACION"});
        cmbMatTutoria.setName("cmbMatTutoria");
        cmbFranjaTutoria = new JComboBox<>(new String[]{"MANANA", "TARDE"});
        cmbFranjaTutoria.setName("cmbFranjaTutoria");
        btnAgendar = new JButton("Agendar tutoria");
        btnAgendar.setActionCommand("AGENDAR");
        txtCodigoAusencia = new JTextField();
        txtCodigoAusencia.setName("txtCodigoAusencia");
        btnAusencia = new JButton("Registrar ausencia");
        btnAusencia.setActionCommand("AUSENCIA");
        areaResultados = new JTextArea();
        areaResultados.setEditable(false);
        areaResultados.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        JPanel columna = new JPanel();
        columna.setLayout(new BoxLayout(columna, BoxLayout.Y_AXIS));
        JPanel p1 = new JPanel(new GridLayout(6, 2, 5, 5));
        p1.setBorder(BorderFactory.createTitledBorder("RF1. Tutores"));
        p1.add(new JLabel("Codigo:"));
        p1.add(txtCodigo);
        p1.add(new JLabel("Nombre:"));
        p1.add(txtNombre);
        p1.add(new JLabel("Materia:"));
        p1.add(cmbMateria);
        p1.add(new JLabel("Franja:"));
        p1.add(cmbFranja);
        p1.add(new JLabel("Cupos:"));
        p1.add(txtCupos);
        p1.add(btnRegistrarTutor);
        p1.add(btnVerEstado);
        columna.add(p1);
        JPanel p2 = new JPanel(new GridLayout(6, 2, 5, 5));
        p2.setBorder(BorderFactory.createTitledBorder("RF2. Agendar tutoria"));
        p2.add(new JLabel("Codigo estudiante:"));
        p2.add(txtCodigoEst);
        p2.add(new JLabel("Nombre estudiante:"));
        p2.add(txtEstudiante);
        p2.add(new JLabel("Semestre:"));
        p2.add(txtSemestre);
        p2.add(new JLabel("Materia:"));
        p2.add(cmbMatTutoria);
        p2.add(new JLabel("Franja:"));
        p2.add(cmbFranjaTutoria);
        p2.add(new JLabel(""));
        p2.add(btnAgendar);
        columna.add(p2);
        JPanel p3 = new JPanel(new GridLayout(2, 2, 5, 5));
        p3.setBorder(BorderFactory.createTitledBorder("RF3. Ausencia de tutor"));
        p3.add(new JLabel("Codigo tutor:"));
        p3.add(txtCodigoAusencia);
        p3.add(new JLabel(""));
        p3.add(btnAusencia);
        columna.add(p3);

        JPanel izquierda = new JPanel(new BorderLayout());
        izquierda.add(columna, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(areaResultados);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultados"));

        setLayout(new BorderLayout(8, 8));
        add(izquierda, BorderLayout.WEST);
        add(scroll, BorderLayout.CENTER);
    }

    public void agregarOyente(ActionListener oyente) {
        btnRegistrarTutor.addActionListener(oyente);
        btnVerEstado.addActionListener(oyente);
        btnAgendar.addActionListener(oyente);
        btnAusencia.addActionListener(oyente);
    }

    public String getCodigo() {
        return txtCodigo.getText().trim();
    }
    public String getNombre() {
        return txtNombre.getText().trim();
    }
    public String getMateria() {
        return (String) cmbMateria.getSelectedItem();
    }
    public String getFranja() {
        return (String) cmbFranja.getSelectedItem();
    }
    public String getCupos() {
        return txtCupos.getText().trim();
    }
    public String getCodigoEst() {
        return txtCodigoEst.getText().trim();
    }
    public String getEstudiante() {
        return txtEstudiante.getText().trim();
    }
    public String getSemestre() {
        return txtSemestre.getText().trim();
    }
    public String getMatTutoria() {
        return (String) cmbMatTutoria.getSelectedItem();
    }
    public String getFranjaTutoria() {
        return (String) cmbFranjaTutoria.getSelectedItem();
    }
    public String getCodigoAusencia() {
        return txtCodigoAusencia.getText().trim();
    }

    public void mostrar(String texto) {
        areaResultados.append(texto + "\n\n");
        areaResultados.setCaretPosition(areaResultados.getDocument().getLength());
    }
}
