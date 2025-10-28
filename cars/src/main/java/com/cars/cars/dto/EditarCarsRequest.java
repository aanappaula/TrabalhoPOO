package com.cars.cars.dto;

public record EditarCarsRequest(
        Long id,
        String marca,
        String modelo,
        Integer ano,
        String cor,
        String placa,
        Double preco,
        String tipoCombustivel,
        String fotoUrl
) {
}