package com.car.microservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.car.microservice.entity.Car;
import com.car.microservice.service.CarService;

@RestController 
@RequestMapping("/car")
public class CarController {

	
	@Autowired
	private CarService serviceCar;
	
	@GetMapping("/allCar")
	public ResponseEntity<List<Car>> getAll(){
		
		List<Car> listCars = serviceCar.getAll();
		 if(listCars.isEmpty()) {
			 return ResponseEntity.noContent().build();
		 }
		 return ResponseEntity.ok(listCars);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Car> getCar(@PathVariable int id ){
	    Car car = serviceCar.getCarById(id);
	     if(car == null) {
	    	 return ResponseEntity.noContent().build();
	     }
	     return ResponseEntity.ok(car);
	}
	
	@PostMapping
	public ResponseEntity<Car> save(@RequestBody Car car){
	      	Car nuevoUser = serviceCar.save(car);
	      	return ResponseEntity.ok(nuevoUser);
	}
	
	@GetMapping("/usuario/{id}")
	public ResponseEntity<List<Car>> getListaCarPorUser(@PathVariable int id){
		List<Car> cars = serviceCar.byCarId(id);
		if(cars.isEmpty()) {
	    	 return ResponseEntity.noContent().build();
	     }
	     return ResponseEntity.ok(cars);
		
	}
}
