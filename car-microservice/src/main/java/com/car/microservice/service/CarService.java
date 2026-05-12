package com.car.microservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.car.microservice.entity.Car;
import com.car.microservice.repository.CarRepository;

@Service
public class CarService {

	@Autowired
	private CarRepository carRepo;
	
	/***
	 * Lista todos los carros dados de alta
	 * @return
	 */
	public List<Car> getAll(){
		return carRepo.findAll();
	}
	
	
	public Car getCarById(int id) {
		return carRepo.findById(id).orElse(null);
	}
	
	/***
	 * Agregar un carro
	 * @param car
	 * @return
	 */
	public Car save(Car car) {
		Car newUsuario = carRepo.save(car);
		return newUsuario;
	}
	
	/**
	 * Obtiene los carros que tenga un usuario
	 * @param usuarioId
	 * @return
	 */
	public List<Car> byCarId(int usuarioId){
		return carRepo.findByUsuarioId(usuarioId);
	}
}
