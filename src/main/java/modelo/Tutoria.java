/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author auxiliar
 */
public class Tutoria {
    private String codigoE;
    private String nombreE;
    private int Semestre;
    private String nomMateria;
    private String franjaE;
    private String estadoT;

    public Tutoria(String codigoE, String nombreE, int Semestre, String nomMateria, String franjaE, String estadoT) {
        this.codigoE = codigoE;
        this.nombreE = nombreE;
        this.Semestre = Semestre;
        this.nomMateria = nomMateria;
        this.franjaE = franjaE;
        this.estadoT = estadoT;
    }
     public boolean estaVigente()
     {
        if (estadoT.equals("PROGRAMADA"))
        {
            return true;
        }
        if (estadoT.equals("REASIGNADA"))
        {
            return true;
        }
        return false;
     }

    public String getCodigoE() {
        return codigoE;
    }

    public void setCodigoE(String codigoE) {
        this.codigoE = codigoE;
    }

    public String getNombreE() {
        return nombreE;
    }

    public void setNombreE(String nombreE) {
        this.nombreE = nombreE;
    }

    public int getSemestre() {
        return Semestre;
    }

    public void setSemestre(int Semestre) {
        this.Semestre = Semestre;
    }

    public String getNomMateria() {
        return nomMateria;
    }

    public void setNomMateria(String nomMateria) {
        this.nomMateria = nomMateria;
    }

    public String getFranjaE() {
        return franjaE;
    }

    public void setFranjaE(String franjaE) {
        this.franjaE = franjaE;
    }

    public String getEstadoT() {
        return estadoT;
    }

    public void setEstadoT(String estadoT) {
        this.estadoT = estadoT;
    }
     
}
