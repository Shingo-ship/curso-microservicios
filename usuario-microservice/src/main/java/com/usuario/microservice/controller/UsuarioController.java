package com.usuario.microservice.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.usuario.microservice.entity.Usuario;
import com.usuario.microservice.modelos.Car;
import com.usuario.microservice.modelos.Moto;
import com.usuario.microservice.service.UsuarioService;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

	@Autowired
	private UsuarioService  userService;
	
	@GetMapping("/all")
	public ResponseEntity<List<Usuario>> getAll(){
		
		List<Usuario> listUsuarios = userService.getAll();
		 if(listUsuarios.isEmpty()) {
			 return ResponseEntity.noContent().build();
		 }
		 return ResponseEntity.ok(listUsuarios);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Usuario> getUsuario(@PathVariable("id") int id ){
	    Usuario usuario = userService.getUsuarioById(id);
	     if(usuario == null) {
	    	 return ResponseEntity.noContent().build();
	     }
	     return ResponseEntity.ok(usuario);
	}
	
	@PostMapping
	public ResponseEntity<Usuario> save(@RequestBody Usuario user){
	      	Usuario nuevoUser = userService.save(user);
	      	return ResponseEntity.ok(nuevoUser);
	}
	
	/***
	 * Invoca el metodo getCars que esta en UsuarioService RestTemplate
	 * @param id
	 * @return
	 */
	@GetMapping("/car/{id}")
	public ResponseEntity<List<Car>> getCars(@PathVariable int id){
//		Usuario usuario = userService.getUsuarioById(usuarioId);
//		if(usuario == null) {
//			return ResponseEntity.notFound().build();
//		}
		
		List<Car> ListCars = userService.getCars(id);
		return ResponseEntity.ok(ListCars);
	}
	
	/***
	 * Invoca el metodo getMoto que esta en UsuarioService RestTemplate
	 * @param id
	 * @return
	 */
	@GetMapping("/motos/{id}")
	public ResponseEntity<List<Moto>> listarMotos(@PathVariable int id){
//		Usuario usuario = userService.getUsuarioById(id);
//		if(usuario == null) {
//			return ResponseEntity.notFound().build();
//		}
		
		List<Moto> ListaMotos = userService.getMotos(id);
		return ResponseEntity.ok(ListaMotos);
	}
	
	/***
	 * Metodo que invoca carFeingClient
	 * @param usuarioId
	 * @param car
	 * @return
	 */
	@PostMapping("/car/{usuarioId}")
	public ResponseEntity<Car> guardarCarroFeing(@PathVariable int usuarioId,@RequestBody Car car){
		Car carNew = userService.saveCar(usuarioId,car);
		return ResponseEntity.ok(carNew);
		
	}
	
	/***
	 * Metodo que invoca motoFeingClient
	 * @param usuarioId
	 * @param moto
	 * @return
	 */
	@PostMapping("/moto/{usuarioId}")
	public ResponseEntity<Moto> guardarMoto(@PathVariable int usuarioId,@RequestBody Moto moto){
		Moto nuevaMoto = userService.saveMoto(usuarioId, moto);
		return ResponseEntity.ok(nuevaMoto);
	}
	
	
	@GetMapping("/todos/{usuarioId}")
	public ResponseEntity<Map<String, Object>> listarTodosLosVehiculos(@PathVariable int usuarioId){
		Map<String,Object> resultado = userService.getUsuarioAndVehiculos(usuarioId);
		return ResponseEntity.ok(resultado);
	}
}
