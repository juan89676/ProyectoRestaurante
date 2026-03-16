package com.mx.ApiRestRestaurante.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestRestaurante.Repository.InterfaceMesero;
import com.mx.ApiRestRestaurante.entity.Mesero;

@Service
public class MeseroServImplem {
@Autowired
InterfaceMesero intMesero;

@Transactional(readOnly = true)
public List<Mesero> mostrarMesero(){
	return (List<Mesero>) intMesero.findAll();
}

@Transactional
public boolean guardarmesero(Mesero mesero) {
	
	
	boolean bandera = false;
	for(Mesero m: mostrarMesero()) {
		if(
		   m.getNombre().equalsIgnoreCase(mesero.getNombre()) &&
		   m.getApp().equalsIgnoreCase(mesero.getApp()) &&
		   m.getApm().equalsIgnoreCase(mesero.getApm()) ||
		   m.getIdMesero() == mesero.getIdMesero()
				) {
			bandera =true;
			break;
		}
	}
	
	if(!bandera)
		intMesero.save(mesero);
	return bandera;
}

public Mesero buscarMesero(Integer id) {
	Mesero meseroEncontrado = intMesero.findById(id).orElse(null);
	return meseroEncontrado;
}

public boolean editarMesero(Mesero mesero) {
	if(buscarMesero(mesero.getIdMesero()) != null) {
		intMesero.save(mesero);
		return true;
	}
	else
		return false;
}
public boolean eliminarMesero(Integer id) {
	if(buscarMesero(id) != null) {
		intMesero.deleteById(id);
		return true;
	}
	else
		return false;
}

	
}
