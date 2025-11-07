/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mvcdao;

/**
 * Archivo de prueba
 * @author jesus
 */
import Controlador.MascotaControlador;

public class Mvcdao {
    public static void main(String[] args) {
        MascotaControlador mascotaControl = new MascotaControlador();
        
        mascotaControl.consultarMascota("12");
    }
}
