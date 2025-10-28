package com.cars.cars.repository;

import com.cars.cars.entity.Cars;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CarsRepository extends JpaRepository<Cars, Long> {
    @Query(value = "select distinct marca from cars order by TRANSLATE(marca, 'ÁÉÍÓÚÂÊÎÔÛÃÕÀÈÌÒÙÇáéíóúâêîôûãõàèìòùç', 'AEIOUAEIOUAEOUCaeiouaeiouaoaeiouc')", nativeQuery = true)
    List<String> findAllMarcas();

    List<Cars> findByMarcaOrderByModelo(String marca);

    List<Cars> findByAnoOrderByMarcaAscModeloAsc(Integer ano);

    List<Cars> findByPrecoBetween(Double precoMin, Double precoMax);
}
