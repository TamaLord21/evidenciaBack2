package com.example.parcial2.servicios;

import com.example.parcial2.dto.SalaDTO;
import com.example.parcial2.mapas.IMapaSala;
import com.example.parcial2.modelos.Sala;
import com.example.parcial2.repositorios.ISalaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalaServicio {

    @Autowired
    ISalaRepositorio repositorio;

    @Autowired
    IMapaSala mapaSala;

    public SalaDTO guardar(Sala datos) throws Exception{
        try {

            return this.mapaSala.convertir(this.repositorio.save(datos));
        } catch (Exception error) {
            throw new Exception("Error ome bobo");
        }
    }

}
