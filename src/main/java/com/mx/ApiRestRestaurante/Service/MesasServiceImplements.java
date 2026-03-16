package com.mx.ApiRestRestaurante.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestRestaurante.Repository.InterfaceMesas;
import com.mx.ApiRestRestaurante.Repository.InterfaceMesero;
import com.mx.ApiRestRestaurante.entity.Mesas;
import com.mx.ApiRestRestaurante.entity.Mesero;

@Service
public class MesasServiceImplements {

	@Autowired
	InterfaceMesas intMesas;
	
	@Autowired
	InterfaceMesero intMesero;
	
	@Transactional(readOnly = true)
	public List<Mesas> mostrarMesas(){
	return (List<Mesas>) intMesas.findAll();
	}
	@Transactional
	public String guardarMesas(Mesas mesa) {
		Mesas buscarXMesa = intMesas.findById(mesa.getId()).orElse(null);
		Mesero buscarXmesero = intMesero.findById(mesa.getMesero().getIdMesero()).orElse(null);
		Mesas buscarIdNumMesa = intMesas.guardarMesa(mesa.getId(), mesa.getNumMesa());
	if(buscarXmesero !=null) {
		
		if(buscarIdNumMesa !=null)
			return ("Mesaencontrada");
		else if(buscarXMesa != null)
			return ("Mesaidencontrado");
		else {
			intMesas.save(mesa);
			return("NuevaMesa");
		}		
	}
	return ("Meseroidnoencontrado");
	}
	
	public Mesas buscarMesa(Integer id) {
		Mesas mesaBuscar = intMesas.findById(id).orElse(null);
		return mesaBuscar;
	}
	
	public String editarMesa(Mesas mesa) {
		Mesas mesaEncontrada = intMesas.findById(mesa.getId()).orElse(null);
		Mesero meseroEncontrado = intMesero.findById(mesa.getMesero().getIdMesero()).orElse(null);
	
		if(meseroEncontrado != null) {
			if(mesaEncontrada !=null) {
				intMesas.save(mesa);
				return ("Editado");
			}
			else
				return ("idmesanoexiste");
		}
		else
			return ("idmeseronoexiste");
	
	}
	
	public boolean eliminarMesa(Integer id) {
		if(buscarMesa(id) != null) {
			intMesas.deleteById(id);
			return true;
		}
		else
			return false;
	}
	
}
