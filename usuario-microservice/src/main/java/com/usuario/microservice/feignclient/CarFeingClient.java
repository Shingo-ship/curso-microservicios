package com.usuario.microservice.feignclient;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.usuario.microservice.modelos.Car;

@FeignClient(name="car-microservice", url="http://localhost:8002", path = "/car") 
public interface CarFeingClient {

	@PostMapping()
	public Car save(@RequestBody Car car);
	
	@GetMapping("/usuario/{usuarioId}")
	public List<Car> getCarros(@PathVariable int usuarioId);
}
