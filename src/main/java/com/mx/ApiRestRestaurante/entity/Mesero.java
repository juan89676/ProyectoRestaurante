package com.mx.ApiRestRestaurante.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "MESERO")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Mesero {

	@Id
	@Column(name = "ID_MESERO")
	private Integer idMesero;
	
	@Column(name = "NOMBRE")
	private String nombre;
	
	@Column(name = "APP")
	private String app;
	
	@Column(name = "APM")
	private String apm;
	
	@Column(name = "SUELDO")
	private Integer sueldo;
	
	@OneToMany(mappedBy = "mesero", cascade = CascadeType.ALL)
	@JsonIgnore
	private List<Mesas> listaMesas = new ArrayList<>();
	
}
