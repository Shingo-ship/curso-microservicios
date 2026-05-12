package com.usuario.microservice.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.usuario.microservice.entity.Usuario;
import com.usuario.microservice.feignclient.CarFeingClient;
import com.usuario.microservice.feignclient.MotoFeingClient;
import com.usuario.microservice.modelos.Car;
import com.usuario.microservice.modelos.Moto;
import com.usuario.microservice.repository.UsuarioRepository;

@Service
public class UsuarioService {
	
	@Autowired
	private RestTemplate restTemplate;
	
	@Autowired
	private UsuarioRepository repo;
	
	@Autowired
	private CarFeingClient carFeingClient;
	
	@Autowired
	private MotoFeingClient motoFeingClient;
	
	/**
	 * Se usa RestTemplate para comunicar los MicroServicios user-Car
	 * @param usuarioId
	 * @return
	 */
	public List<Car> getCars(int usuarioId){
		List<Car> lstCars = restTemplate.getForObject("http://localhost:8002/car/usuario/" + usuarioId, List.class);
    return lstCars;
	}
	
	/**
	 * Se usa RestTemplate para comunicar los MicroServicios user-moto
	 * @param usuarioId
	 * @return
	 */
	public List<Moto> getMotos(int usuarioId){
		List<Moto> lstMotos = restTemplate.getForObject("http://localhost:8003/moto/usuario/" + usuarioId, List.class);
    return lstMotos;
	}

	
	public List<Usuario> getAll(){
		return repo.findAll();
	}
	
	
	public Usuario getUsuarioById(int id) {
		return repo.findById(id).orElse(null);
	}
	
	public Usuario save(Usuario usuario) {
		Usuario newUsuario = repo.save(usuario);
		return newUsuario;
	}
	
	/**
	 * Metodo Feing para comunicarse con el MicroServicio Car
	 * @param usuarioId
	 * @param car
	 * @return
	 */
    public Car saveCar(int usuarioId,Car car) {
    	car.setUsuarioId(usuarioId);
    	Car nuevoCar = carFeingClient.save(car);
    	
    	return nuevoCar;
    } 
    
    
    /**
     * Metodo Feing para comunicarse con el MicroServicio Moto
     * @param usuarioId
     * @param moto
     * @return
     */
    public Moto saveMoto(int usuarioId,Moto moto) {
		moto.setUsuarioId(usuarioId);
		Moto nuevaMoto = motoFeingClient.save(moto);
		return nuevaMoto;
	}
    
    public Map<String, Object> getUsuarioAndVehiculos(int usuarioId){
		Map<String,Object> resultado = new HashMap<>();
		Usuario usuario = repo.findById(usuarioId).orElse(null);
		
		if(usuario == null) {
			resultado.put("Mensaje", "El usuario no existe");
			return resultado;
		}
		
		resultado.put("Usuario",usuario);
		List<Car> carros = carFeingClient.getCarros(usuarioId);
		if(carros.isEmpty()) {
			resultado.put("Carros", "El usuario no tiene carros");
		}
		else {
			resultado.put("Carros", carros);
		}
		
		List<Moto> motos = motoFeingClient.getMotos(usuarioId);
		if(motos.isEmpty()) {
			resultado.put("Motos", "El usuario no tiene motos");
		}		
		else {
			resultado.put("Motos", motos);
		}
		return resultado;
	}
}
