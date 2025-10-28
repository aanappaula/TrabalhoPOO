package com.cars.cars.dto;

public record CriarCarsRequest(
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