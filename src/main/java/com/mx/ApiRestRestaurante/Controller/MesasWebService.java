package com.mx.ApiRestRestaurante.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestRestaurante.Service.MesasServiceImplements;
import com.mx.ApiRestRestaurante.entity.Mesas;

@RestController
@RequestMapping(path = "Mesas")
@CrossOrigin
public class MesasWebService {
	@Autowired 
	MesasServiceImplements mesasImp; 
	
	//http://localhost:9000/Mesas/mostrarMesas
	@GetMapping(path = "mostrarMesas")
	public List<Mesas> mostrarMe(){
		return mesasImp.mostrarMesas();
	}
	//http://localhost:9000/Mesas/guardarMesas
	@PostMapping(path = "guardarMesas")
	public ResponseEntity<?> guardarMesa(@RequestBody Mesas mesa){
		try {
		String buscarTexto = mesasImp.guardarMesas(mesa);
		if(buscarTexto == "Meseroidnoencontrado")
			return new ResponseEntity<String>("No existe el id de padre a usar", HttpStatus.OK);
		else if(buscarTexto == "Mesaidencontrado")
			return new ResponseEntity<String>("El id ya existe", HttpStatus.OK);
		else if(buscarTexto == "Mesaencontrada")
			return new ResponseEntity<String>("El mesa ya existe", HttpStatus.OK);
		else
			return new ResponseEntity<String>("Mesa agregada", HttpStatus.OK);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al guardar", HttpStatus.OK);
		}
	}
	
	//http://localhost:9000/Mesas/buscarMesas
	@PostMapping(path = "buscarMesas")
	public ResponseEntity<?> buscarMesa(@RequestBody Mesas mesa){
		try {
			
		
		Mesas mesaEncontrada = mesasImp.buscarMesa(mesa.getId());
		if(mesaEncontrada !=null)
			return new ResponseEntity<Mesas>(mesaEncontrada, HttpStatus.OK);
		else
			return new ResponseEntity<String>("Id de mesa no encontrada", HttpStatus.OK);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al buscar", HttpStatus.OK);
		}
	}
	//http://localhost:9000/Mesas/editarMesas
	@PostMapping(path = "editarMesas")
	public ResponseEntity<?> editarMesa(@RequestBody Mesas mesa){
		try {
			String buscarTexto = mesasImp.editarMesa(mesa);
			if(buscarTexto.equalsIgnoreCase("idmeseronoexiste"))
				return new ResponseEntity<String>("El id mesero no existe", HttpStatus.OK);
			else if(buscarTexto.equalsIgnoreCase("idmesanoexiste"))
				return new ResponseEntity<String>("El id de mesa no existe", HttpStatus.OK);
			else
				return new ResponseEntity<String>("Dato actualizado", HttpStatus.OK);
			
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al actualizar", HttpStatus.OK);
			
		}
		
	}
	//http://localhost:9000/Mesas/EliminarMesas
	@PostMapping(path = "EliminarMesas")
	public ResponseEntity<?> eliminarMesa(@RequestBody Mesas mesa){ 
	boolean condicion = mesasImp.eliminarMesa(mesa.getId());
	try {
		
	
	if(condicion == false)
		return new ResponseEntity<String>("El id de mesa a eliminar no existe", HttpStatus.OK);
	else
		return new ResponseEntity<String>("Mesa eliminada", HttpStatus.OK);
	} catch (Exception e) {
		// TODO: handle exception
		return new ResponseEntity<String>("Error al guardar", HttpStatus.OK);
	}
	}
	
}
