package Implementacion;

import java.util.List;
import java.util.Scanner;
import java.io.*;
import javax.swing.JOptionPane;
import Modelo.Mascota;
import java.util.ArrayList;
import DAO.*;
import Modelo.Cliente;

public class MascotaDAOFile implements MascotaDAO, ClienteDAO {

    private static final String DELIMITADOR_ARCHIVO = ",";
    private static final char FLAG_CLIENTE = ';';
    private static final String FILE_NAME = "mascotasDTO.txt";
    private BufferedWriter escritorBuffer;
    private BufferedReader lectorBuffer;
    private FileWriter escritorArchivo;
    private FileReader lectorArchivo;
    private File archivoMascotas;

    public MascotaDAOFile() {
        archivoMascotas = new File(FILE_NAME);
    }

    @Override
    public boolean almacenarMascota(Mascota mascota) {
        StringBuilder sb = new StringBuilder();
        
        sb.append(mascota.getId());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getNombre());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getEdad());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getRaza());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getGenero());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(mascota.getPeso());
        

        try {

            escritorArchivo = new FileWriter(archivoMascotas, true);
            escritorBuffer = new BufferedWriter(escritorArchivo);
            escritorBuffer.write(sb.toString());
            escritorBuffer.newLine();
            escritorBuffer.close();
            return true;
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,"Error");
        }
        return false;
    }

    @Override
    public Mascota consultarMascota(String identificacion) {
        String linea;
        try {
            lectorArchivo = new FileReader(archivoMascotas);
            lectorBuffer = new BufferedReader(lectorArchivo);

            while ((linea = lectorBuffer.readLine()) != null) {
                if (linea.charAt(0) == FLAG_CLIENTE) {
                    continue;
                }
                if (linea.substring(0, linea.indexOf(",")).equals(identificacion)) {
                    String parametros[] = linea.split(",");
                    return (new Mascota(parametros[1], Integer.parseInt(parametros[2]),
                    parametros[3], parametros[4].charAt(0), Double.parseDouble(parametros[5]),
                    parametros[0]));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Mascota> listarMascotas() {
        archivoMascotas = new File(FILE_NAME);
        String linea;
        List<Mascota> mascotas = new ArrayList<>();
        try {
            lectorArchivo = new FileReader(archivoMascotas);
            lectorBuffer = new BufferedReader(lectorArchivo);
            while ((linea = lectorBuffer.readLine()) != null) {
                String parametros[] = linea.split(",");
                mascotas.add(new Mascota(parametros[1], Integer.parseInt(parametros[2]),
                    parametros[3], parametros[4].charAt(0), Double.parseDouble(parametros[5]),
                    parametros[0]));
            }
            return mascotas;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean eliminarMascota(String identificacion) {
        String linea;
        archivoMascotas = new File(FILE_NAME);
        File archivoTemporal = new File("temporal.txt");

        try {
            lectorArchivo = new FileReader(archivoMascotas);
            lectorBuffer = new BufferedReader(lectorArchivo);

            escritorArchivo = new FileWriter(archivoTemporal, true);
            escritorBuffer = new BufferedWriter(escritorArchivo);

            while ((linea = lectorBuffer.readLine()) != null) {
                if (linea.substring(0, linea.indexOf(",")).equals(identificacion)) {
                    System.out.println("coincide");
                    escritorBuffer.write("");
                } else {
                    escritorBuffer.write(linea);
                    escritorBuffer.newLine();
                }
            }
            escritorBuffer.close();
            lectorBuffer.close();

            escritorBuffer = new BufferedWriter(new FileWriter(archivoMascotas));
            lectorBuffer = new BufferedReader(new FileReader(archivoTemporal));
            while ((linea = lectorBuffer.readLine()) != null) {
                escritorBuffer.write(linea);
                escritorBuffer.newLine();
            }
            escritorBuffer.close();
            lectorBuffer.close();
            System.out.println(archivoTemporal.delete());
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error");
            System.out.println(e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (null != lectorArchivo) {
                    lectorArchivo.close();
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error");
            }
        }
        return false;
    }

    @Override
    public boolean actualizarMascota(Mascota mascota) {
        archivoMascotas = new File(FILE_NAME);
        String linea;
        try {
            lectorArchivo = new FileReader(archivoMascotas);
            lectorBuffer = new BufferedReader(lectorArchivo);

            while ((linea = lectorBuffer.readLine()) != null) {
                if (linea.substring(0, linea.indexOf(",")).equals(mascota.getId())) {
                    lectorBuffer.close();
                    eliminarMascota(mascota.getId());
                    almacenarMascota(mascota);
                    return true;
                }
            }
            
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean almacenarCliente(Cliente cliente) {
        StringBuilder sb = new StringBuilder();
        
        sb.append(FLAG_CLIENTE);
        sb.append(cliente.getIdentificacion());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(cliente.getNombres());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(cliente.getNumeroContacto());
        sb.append(DELIMITADOR_ARCHIVO);
        sb.append(cliente.getDireccionContacto());
        sb.append(DELIMITADOR_ARCHIVO);
        
        try {
            escritorArchivo = new FileWriter(archivoMascotas, true);
            escritorBuffer = new BufferedWriter(escritorArchivo);
            escritorBuffer.write(sb.toString());
            escritorBuffer.newLine();
            escritorBuffer.close();
            return true;
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,"Error");
        }
        return false;
    }

    @Override
    public Cliente consultarCliente(String identificacion) {
        String linea;
        try {
            lectorArchivo = new FileReader(archivoMascotas);
            lectorBuffer = new BufferedReader(lectorArchivo);

            while ((linea = lectorBuffer.readLine()) != null) {
                if (linea.charAt(0) != FLAG_CLIENTE) {
                    continue;
                }
                if (linea.substring(1, linea.indexOf(",")).equals(identificacion)) {
                    String parametros[] = linea.split(",");
                    return (new Cliente(parametros[0].substring(1), parametros[1], parametros[2], parametros[3]));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Cliente> listarClientes() {
        archivoMascotas = new File(FILE_NAME);
        String linea;
        List<Cliente> clientes = new ArrayList<>();
        try {
            lectorArchivo = new FileReader(archivoMascotas);
            lectorBuffer = new BufferedReader(lectorArchivo);
            while ((linea = lectorBuffer.readLine()) != null) {
                if (linea.charAt(0) != FLAG_CLIENTE) continue;
                String parametros[] = linea.split(",");
                clientes.add(new Cliente(parametros[0].substring(1), parametros[1], parametros[2], parametros[3]));
            }
            return clientes;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean eliminarCliente(String identificacion) {
        String linea;
        archivoMascotas = new File(FILE_NAME);
        File archivoTemporal = new File("temporal.txt");

        try {
            lectorArchivo = new FileReader(archivoMascotas);
            lectorBuffer = new BufferedReader(lectorArchivo);

            escritorArchivo = new FileWriter(archivoTemporal, true);
            escritorBuffer = new BufferedWriter(escritorArchivo);

            while ((linea = lectorBuffer.readLine()) != null) {
                if (linea.charAt(0) != FLAG_CLIENTE) continue;
                if (linea.substring(1, linea.indexOf(",")).equals(identificacion)) {
                    System.out.println("coincide");
                    escritorBuffer.write("");
                } else {
                    escritorBuffer.write(linea);
                    escritorBuffer.newLine();
                }
            }
            escritorBuffer.close();
            lectorBuffer.close();

            escritorBuffer = new BufferedWriter(new FileWriter(archivoMascotas));
            lectorBuffer = new BufferedReader(new FileReader(archivoTemporal));
            while ((linea = lectorBuffer.readLine()) != null) {
                escritorBuffer.write(linea);
                escritorBuffer.newLine();
            }
            escritorBuffer.close();
            lectorBuffer.close();
            System.out.println(archivoTemporal.delete());
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error");
            System.out.println(e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (null != lectorArchivo) {
                    lectorArchivo.close();
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error");
            }
        }
        return false;
    }

    @Override
    public boolean actualizarCliente(Cliente cliente) {
        archivoMascotas = new File(FILE_NAME);
        String linea;
        try {
            lectorArchivo = new FileReader(archivoMascotas);
            lectorBuffer = new BufferedReader(lectorArchivo);

            while ((linea = lectorBuffer.readLine()) != null) {
                if (linea.charAt(0) != FLAG_CLIENTE) continue;
                if (linea.substring(1, linea.indexOf(",")).equals(cliente.getIdentificacion())) {
                    lectorBuffer.close();
                    eliminarCliente(cliente.getIdentificacion());
                    almacenarCliente(cliente);
                    return true;
                }
            }
            
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

}
