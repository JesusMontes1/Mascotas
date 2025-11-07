package Negocio;

import java.util.List;

import Implementacion.MascotaDAOFile;
import Modelo.*;
import DAO.*;

public class MascotaNegocio {

    private MascotaDAOFile mascotaDAO = new MascotaDAOFile();
    
    public MascotaNegocio(){
        
    }

    public boolean almacenarMascota(Mascota mascota) {
        //Validaciones de negocio y se ejecutarán los casos de uso de la aplicación
        if(consultarMascota(mascota.getId())== null){
            mascotaDAO.almacenarMascota(mascota);
            return true;
        }
        return false;
    }

    public List<Mascota> listarMascotas() { //Dificultades en el nombre
        return mascotaDAO.listarMascotas();
    }
    
    public Mascota consultarMascota(String identificacion){
        return mascotaDAO.consultarMascota(identificacion);
    }
    
    public boolean eliminarMascota(String identificacion){
        if(consultarMascota(identificacion) != null){
            mascotaDAO.eliminarMascota(identificacion);
            return true;
        }
        return false;
    }
    
    public boolean actualizarMascota(Mascota mascota){
        if(consultarMascota(mascota.getId()) != null){
            return mascotaDAO.actualizarMascota(mascota);
        }
        return false;
    }
    
    public boolean almacenarCliente(Cliente cliente) {
        if (mascotaDAO.consultarCliente(cliente.getIdentificacion()) == null) {
            mascotaDAO.almacenarCliente(cliente);
            return true;
        }
        
        return false;
    }
    
    public boolean actualizarCliente(Cliente cliente) {
        if (mascotaDAO.consultarCliente(cliente.getIdentificacion()) != null) {
            return mascotaDAO.actualizarCliente(cliente);
        }
        return false;
    }

}
