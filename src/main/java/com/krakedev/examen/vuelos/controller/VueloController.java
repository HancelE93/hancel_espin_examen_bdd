package com.krakedev.examen.vuelos.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.krakedev.examen.vuelos.entidades.Vuelo;
import com.krakedev.examen.vuelos.services.VueloService;

@RestController
@RequestMapping("/api/vuelos")
public class VueloController {

    private final VueloService vueloService;

  
    public VueloController(VueloService vueloService) {
        this.vueloService = vueloService;
    }

   
    @GetMapping
    public ResponseEntity<?> listar() {

        try {

            List<Vuelo> vuelos = vueloService.listar();

            return ResponseEntity.ok(vuelos);

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al listar vuelos");
        }
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Integer id) {

        Optional<Vuelo> vuelo = vueloService.buscarPorId(id);

        if (vuelo.isPresent()) {

            return ResponseEntity.ok(vuelo.get());
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Vuelo no encontrado");
    }

 
    @PostMapping
    public ResponseEntity<?> insertasr(@RequestBody Vuelo vuelo) {

        try {

            Vuelo nuevo = vueloService.insertar(vuelo);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(nuevo);

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al guardar");
        }
    }

  
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Integer id,
            @RequestBody Vuelo vuelo) {

        Optional<Vuelo> vueloExistente = vueloService.buscarPorId(id);

        if (vueloExistente.isPresent()) {

            Vuelo v = vueloExistente.get();

            v.setCodigo(vuelo.getCodigo());
            v.setPrecioBoleto(vuelo.getPrecioBoleto());
            v.setAsientosDisponibles(vuelo.getAsientosDisponibles());

            vueloService.insertar(v);

            return ResponseEntity.ok(v);
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Vuelo no encontrado");
    }

   
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {

        try {

            Optional<Vuelo> vuelo = vueloService.buscarPorId(id);

            if (vuelo.isPresent()) {

                vueloService.eliminar(id);

                return ResponseEntity.ok("Vuelo eliminado");
            }

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Vuelo no encontrado");

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al eliminar");
        }
    }
    
    @GetMapping("/asientos/{cantidad}")
    public ResponseEntity<?> buscarPorAsientos(@PathVariable Integer cantidad){

        try {

            return ResponseEntity.ok(
                    vueloService.buscarPorAsientos(cantidad)
            );

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error en la búsqueda");
        }
    }
}