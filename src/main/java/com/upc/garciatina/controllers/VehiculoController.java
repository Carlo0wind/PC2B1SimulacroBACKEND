package com.upc.garciatina.controllers;

import com.upc.garciatina.config.ModelMapperConfig;
import com.upc.garciatina.dtos.VehiculoDTO;
import com.upc.garciatina.entities.Vehiculo;
import com.upc.garciatina.interfaces.IVehiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class VehiculoController {
    @Autowired
    private IVehiculoService vehiculoService;
    @Autowired
    private ModelMapperConfig modelMapperConfig;

    @PostMapping("/vehiculo")
    public ResponseEntity<?> save(@RequestBody VehiculoDTO vehiculoDTO) {
        if (vehiculoDTO.getVehiculoId() != null) {
            return ResponseEntity.badRequest().body("No se debe enviar vehiculoId en un POST");
        }
        Vehiculo vehiculo = modelMapperConfig.modelMapper().map(vehiculoDTO, Vehiculo.class);
        vehiculo = vehiculoService.save(vehiculo);
        vehiculoDTO = modelMapperConfig.modelMapper().map(vehiculo, VehiculoDTO.class);
        return ResponseEntity.ok(vehiculoDTO);
    }
    @GetMapping("/vehiculos")
    public List<VehiculoDTO> getAll() {
        List<Vehiculo> vehiculos = vehiculoService.getAll();
        return vehiculos.stream().
                map(vehiculo -> modelMapperConfig.modelMapper().
                        map(vehiculo, VehiculoDTO.class)).
                collect(Collectors.toList());
    }
    @DeleteMapping("/vehiculos/{id}")
    public void delete(@PathVariable Long id) {
        vehiculoService.delete(id);
    }
    @GetMapping("/vehiculo/{id}")
    public ResponseEntity<VehiculoDTO> getById(@PathVariable Long id) {
        Vehiculo vehiculo = vehiculoService.getById(id);
        VehiculoDTO vehiculoDTO = modelMapperConfig.modelMapper().map(vehiculo, VehiculoDTO.class);
        return ResponseEntity.ok(vehiculoDTO);
    }
}
