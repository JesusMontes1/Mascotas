/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.ArrayList;

/**
 *
 * @author EstudianteLIS
 */
public class Vendedor {
    private String nombre;
    private String identificacion;
    private char genero;
    private ArrayList<Venta> ventas;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public char getGenero() {
        return genero;
    }

    public void setGenero(char genero) {
        this.genero = genero;
    }
    
    public ArrayList<Venta> getVentas() {
        return ventas;
    }
    
    public void setVentas(ArrayList<Venta> v) {
        this.ventas = v;
    }
    
    public void addVentas(Venta v) {
        this.ventas.add(v);
    }
}
