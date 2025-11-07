/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package DAO;

import java.util.List;
import Modelo.Cliente;

/**
 *
 * @author EstudianteLIS
 */
public interface ClienteDAO {
    public boolean almacenarCliente(Cliente cliente);
    public Cliente consultarCliente(String identificacion);
    public List<Cliente> listarClientes();
    public boolean eliminarCliente(String identificacion);
    public boolean actualizarCliente(Cliente cliente);
}
