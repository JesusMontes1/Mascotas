package DAO;

import java.util.List;
import Modelo.Mascota;

public interface MascotaDAO {
	
	public boolean almacenarMascota(Mascota mascota);
	public Mascota consultarMascota(String identificacion);
	public List<Mascota> listarMascotas();
	public boolean eliminarMascota(String identificacion);
	public boolean actualizarMascota(Mascota mascota);
	

}
