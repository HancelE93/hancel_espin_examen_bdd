package com.krakedev.examen.vuelos.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.krakedev.examen.vuelos.entidades.Vuelo;
import com.krakedev.examen.vuelos.repositories.VueloRepository;

@Service
public class VueloService {

    private final VueloRepository vueloRepository;

   
    public VueloService(VueloRepository vueloRepository) {
        this.vueloRepository = vueloRepository;
    }

    public Vuelo insertar(Vuelo vuelo) {
        return vueloRepository.save(vuelo);
    }

    
    
    public List<Vuelo> listar() {
        return vueloRepository.findAll();
    }

 
    public Optional<Vuelo> buscarPorId(Integer id) {
        return vueloRepository.findById(id);
    }

    public Vuelo actualizar(Integer id, Vuelo vueloActualizado) {

        Optional<Vuelo> vueloExistente = vueloRepository.findById(id);

        if (vueloExistente.isPresent()) {

            Vuelo vuelo = vueloExistente.get();

            vuelo.setCodigo(vueloActualizado.getCodigo());
            vuelo.setPrecioBoleto(vueloActualizado.getPrecioBoleto());
            vuelo.setAsientosDisponibles(vueloActualizado.getAsientosDisponibles());
            vuelo.setDestino(vueloActualizado.getDestino());

            return vueloRepository.save(vuelo);
        }

        return null;
    }
    
    public void eliminar(Integer id) {
        vueloRepository.deleteById(id);
    }
    
    public List<Vuelo> buscarPorAsientos(Integer asientos){
        return vueloRepository.findByAsientosDisponiblesGreaterThan(asientos);
    }
}