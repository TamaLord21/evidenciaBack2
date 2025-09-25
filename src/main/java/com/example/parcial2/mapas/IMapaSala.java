package com.example.parcial2.mapas;

import com.example.parcial2.dto.SalaDTO;
import com.example.parcial2.modelos.Cine;
import com.example.parcial2.modelos.Sala;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface IMapaSala {

        @Mapping(source = "nombre", target = "nombre")

        SalaDTO convertir(Sala sala);
}
