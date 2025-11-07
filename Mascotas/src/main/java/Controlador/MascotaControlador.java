package Controlador;

import Modelo.*;
import Negocio.MascotaNegocio;
import Vista.TablaMascotas;
import javax.swing.JOptionPane;

public class MascotaControlador {

    MascotaNegocio mascotaNegocio = new MascotaNegocio();

    public void almacenarMascota(String nombre, int edad, String raza, String genero, double peso, String identificacion){
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if((!nombre.matches("[a-zA-Z ]*")) || (!raza.matches("[a-zA-Z]*")) ){
            datosErroneos("El nombre y la raza sólo pueden contener letras");
            return;
        }if(!(genero.equalsIgnoreCase("M") || genero.equalsIgnoreCase("F"))){
            datosErroneos("Por favor ingrese en el género \"F\" para femenino o \"M\" "
                    + "para masculino (sin comillas)");
            return;
        }if(!identificacion.matches("[0-9]*")){
            datosErroneos("La identificacion debe ser un número sin puntos ni comas");
            return;
        }

        if(nombre.equals("") || raza.equals("")|| genero.equals("")|| identificacion.equals("")){
            JOptionPane.showMessageDialog(null,"Debe de completar todos los campos para poder almacenar una mascota, intentelo de nuevo.");
            //return;
        }else{
            char generoChar = genero.charAt(0);
            Mascota mascota = new Mascota(nombre, edad, raza, generoChar, peso, identificacion);
            if(mascotaNegocio.almacenarMascota(mascota)==true){
                operacionExitosa("Se ha almacenado la mascota");
            }else{
                if(JOptionPane.showConfirmDialog(null, "La mascota ya se encuentra registrada, ¿desea"
                                + " actualizar la información con los datos ingresados?", "Mascota existente",
                        JOptionPane.YES_NO_OPTION) == 0){
                    actualizarMascota(nombre, edad, raza, genero, peso, identificacion);
                }
            }
            //return;
        }
    }
    
    public void consultarMascota(String identificacion){
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if(!identificacion.matches("[0-9]*")){
            datosErroneos("La identificacion debe ser un número sin puntos ni comas");
            return;
        }
        if(identificacion.equals("")){
            JOptionPane.showMessageDialog(null,"Debe de ingresar una identificacion.");
            return;
        }
        Mascota mascota = mascotaNegocio.consultarMascota(identificacion);
        if(mascota == null){
            operacionExitosa("El número de identificacion ingresado no coincide con ninguno de "
                    + "las identificaciones registradas");
        }else {
            operacionExitosa("Datos personales:\n\n" + mascota.toString());
        }
    }
    
    public void eliminarMascota(String identificacion){
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if(!identificacion.matches("[0-9]*")){
            datosErroneos("El identificacion debe ser un número sin puntos ni comas");
            return;
        }
        
        if(mascotaNegocio.eliminarMascota(identificacion)){
            operacionExitosa("Se ha eliminado la mascota");
        }else{
            JOptionPane.showMessageDialog(null, "Ninguna mascota coincide con el número de identificacion ingresado",
                    "Mascota no encontrado", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void actualizarMascota(String nombre, int edad, String raza, String genero, double peso, String identificacion){
        //Matches verifica que el sting contenga solo los caracteres indicados,
        //por ejemplo letras, números o espacios en blanco
        if((!nombre.matches("[a-zA-Z ]*")) || (!raza.matches("[a-zA-Z]*"))){
            datosErroneos("El nombre y el apellido sólo pueden contener letras");
            return;
        }if(!(genero.equals("M") || genero.equals("F"))){
            datosErroneos("Por favor ingrese en el género \"F\" para femenino o \"M\" "
                    + "para masculino (sin comillas)");
            return;
        }if(!identificacion.matches("[0-9]*")){
            datosErroneos("El documento debe ser un número sin puntos ni comas");
            return;
        }
        if(nombre.equals("") || raza.equals("")|| genero.equals("")|| identificacion.equals("")){
            JOptionPane.showMessageDialog(null,"Debe de completar todos los campos para poder actualizar una mascota, intentelo de nuevo.");
            //return;
        }else {
            char generoChar = genero.charAt(0);
            Mascota mascota = new Mascota(nombre, edad, raza, generoChar, peso, identificacion);
            if (mascotaNegocio.actualizarMascota(mascota)) {
                operacionExitosa("Se ha actualizado la mascota");
            } else {
                JOptionPane.showMessageDialog(null, "No se ha podido actualizar la mascota\nPor favor verifique si la mascota se encuentra registrado");
            }
        }
    }
    
    public void listarMascotas(){
        TablaMascotas ventana = new TablaMascotas();
        ventana.llenarTabla();
        ventana.setVisible(true);
    }
    
    public void almacenarCliente(String nombre, String direccion, String numero, String identificacion)
    {
        if (!(nombre.matches("[a-zA-Z]*"))) {
            datosErroneos("El nombre solo puede tener letras.");
            return;
        }
        if (!(numero.matches("[0-9]*")) || !(identificacion.matches("[0-9]*"))) {
            datosErroneos("El numero y la raza no deben tener letras u otros caracteres.");
            return;
        }
        if (nombre.equals("") || direccion.equals("") || numero.equals("") || identificacion.equals("")) {
            JOptionPane.showMessageDialog(null, "Por favor complete todos los campos.");
            return;
        }
        
        Cliente cliente = new Cliente(identificacion, nombre, direccion, numero);
        if (mascotaNegocio.almacenarCliente(cliente)) {
            operacionExitosa("Se ha almacenado el cliente.");
        }
        else {
            if(JOptionPane.showConfirmDialog(null, "La mascota ya se encuentra registrada, ¿desea"
                + " actualizar la información con los datos ingresados?", "Mascota existente",
                JOptionPane.YES_NO_OPTION) == 0) {
                    actualizarCliente(nombre, direccion, numero, identificacion);
            }
        }
    }
    
    public void actualizarCliente(String nombre, String direccion, String numero, String identificacion){
        if (!(nombre.matches("[a-zA-Z]*"))) {
            datosErroneos("El nombre solo puede tener letras.");
            return;
        }
        if (!(numero.matches("[0-9]*")) || !(identificacion.matches("[0-9]*"))) {
            datosErroneos("El numero y la raza no deben tener letras u otros caracteres.");
            return;
        }
        if (nombre.equals("") || direccion.equals("") || numero.equals("") || identificacion.equals("")) {
            JOptionPane.showMessageDialog(null, "Por favor complete todos los campos.");
            return;
        }
        
        Cliente cliente = new Cliente(identificacion, nombre, direccion, numero);
        if (mascotaNegocio.actualizarCliente(cliente)) {
            operacionExitosa("Se ha actualizado la mascota");
        } else {
            JOptionPane.showMessageDialog(null, "No se ha podido actualizar la mascota\nPor favor verifique si la mascota se encuentra registrado");
        }
    }
    
    public void operacionExitosa(String mensaje){
        JOptionPane.showMessageDialog(null, mensaje, "Operación exitosa", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public void datosErroneos(String mensaje){
        JOptionPane.showMessageDialog(null, mensaje, "Datos incorrectos", JOptionPane.ERROR_MESSAGE);
    }

}
