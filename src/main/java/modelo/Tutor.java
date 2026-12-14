/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;

/**
 *
 * @author auxiliar
 */
public class Tutor {
    private String codigo;
    private String nombre;
    private String materia;
    private String franja;
    private int cupo;
    private String estado;
    private ArrayList<Tutoria> tutorias;

    public Tutor(String codigo, String nombre, String materia, String franja, int cupo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.materia = materia;
        this.franja = franja;
        this.cupo = cupo;
        this.estado = "ACTIVO";
        this.tutorias = new ArrayList<>();
    }
    public boolean tieneCupo()
    {
        if (cupo>0)
        {
            return true;
        }
        return false;
    }
    
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public String getFranja() {
        return franja;
    }

    public void setFranja(String franja) {
        this.franja = franja;
    }

    public int getCupo() {
        return cupo;
    }

    public void setCupo(int cupo) {
        this.cupo = cupo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public ArrayList<Tutoria> getTutorias() {
        return tutorias;
    }

    public void setTutorias(ArrayList<Tutoria> tutorias) {
        this.tutorias = tutorias;
    }

  
    
}
