package com.cars.cars.dto;

import com.cars.cars.entity.Cars;

import java.util.List;

/*
DTO -> Data Transfer Object
Um objeto para transferir dados
Transferência entre camadas do sistema
*/
// record -> criar objetos imutáveis
public record MarcaDTO(
        String nome,
        List<Cars> carros
) {
}