package com.mx.ApiRestRestaurante.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import com.mx.ApiRestRestaurante.entity.Mesas;

public interface InterfaceMesas extends JpaRepository<Mesas, Integer> {

	
	@Query(value = "select * from mesas where id_mesa = :idmesa and num_mesa = :numesa", nativeQuery = true)
	public Mesas guardarMesa(@Param("idmesa") Integer idMesa, @Param("numesa") Integer nuMesa);
	
}
