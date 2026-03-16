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

import com.mx.ApiRestRestaurante.Service.MeseroServImplem;
import com.mx.ApiRestRestaurante.entity.Mesero;

@RestController
@RequestMapping(path = "Mesero")
@CrossOrigin
public class MeseroWebService {

	@Autowired
	MeseroServImplem meseroImplem;
	//http://localhost:9000/Mesero/mostrar
	@GetMapping(path = "mostrar")
	public List<Mesero> mostrarMeseros(){
		return meseroImplem.mostrarMesero();
	}
	//http://localhost:9000/Mesero/guardar
	@PostMapping(path = "guardar")
	public ResponseEntity<?> guardar(@RequestBody Mesero mesero) {
		try {
			boolean condicion = meseroImplem.guardarmesero(mesero);
			
			if(condicion == true)
				return new ResponseEntity<String>("El nombre completo ya existe", HttpStatus.OK);
			else
				return new ResponseEntity<Mesero>(mesero, HttpStatus.CREATED);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al guardar", HttpStatus.OK);
		} 
		
	}
	
	//http://localhost:9000/Mesero/buscar
	@PostMapping(path = "buscar")
	public ResponseEntity<?> buscar(@RequestBody Mesero mesero){
		try {
			Mesero meseroEncontrado = meseroImplem.buscarMesero(mesero.getIdMesero());
			if(meseroEncontrado != null)
				return new ResponseEntity<Mesero>(meseroEncontrado, HttpStatus.OK);
			else
				return new ResponseEntity<String>("No existe el id a buscar", HttpStatus.OK);
			
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al buscar el id", HttpStatus.OK);
		}
	}
	//http://localhost:9000/Mesero/editar
	@PostMapping(path = "editar")
	public ResponseEntity<?> editar(@RequestBody Mesero mesero){
		try {
			boolean condicion = meseroImplem.editarMesero(mesero);
			if(condicion == true)
				return new ResponseEntity<String>("Dato actualizado", HttpStatus.OK);
			else
				return new ResponseEntity<String>("No existe el id a actualizar", HttpStatus.OK);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al editar el id", HttpStatus.OK);
		}
	}
	
	//http://localhost:9000/Mesero/eliminar
		@PostMapping(path = "eliminar")
		public ResponseEntity<?> eliminar(@RequestBody Mesero mesero){
			try {
				boolean condicion = meseroImplem.eliminarMesero(mesero.getIdMesero());
				if(condicion == true)
					return new ResponseEntity<String>("Dato eliminado", HttpStatus.OK);
				else
					return new ResponseEntity<String>("No existe el id a eliminar", HttpStatus.OK);
			} catch (Exception e) {
				// TODO: handle exception
				return new ResponseEntity<String>("Error al eliminar el id", HttpStatus.OK);
			}
		}
	
	
	
}
