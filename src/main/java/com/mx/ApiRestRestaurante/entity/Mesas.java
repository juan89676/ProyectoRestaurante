package com.mx.ApiRestRestaurante.entity;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Table(name = "MESAS")
@NoArgsConstructor
@AllArgsConstructor
@Data

public class Mesas {
	@Id
	@Column(name = "ID_MESA")
	private Integer id;
	
	@Column(name = "NUM_MESA")
	private Integer numMesa;
	
	@Column(name = "NUM_SILLAS")
	private Integer numSillas;
	
@ManyToOne(fetch = FetchType.EAGER)
@JoinColumn(name = "ID_MESERO" )
private Mesero mesero;
	
}
