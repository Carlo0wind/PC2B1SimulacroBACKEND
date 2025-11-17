package com.upc.garciatina.services;

import com.upc.garciatina.entities.Vehiculo;
import com.upc.garciatina.interfaces.IVehiculoService;
import com.upc.garciatina.repositories.VehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class VehiculoService implements IVehiculoService {
    @Autowired
    private VehiculoRepository vehiculoRepository;

    @Override
    public Vehiculo save(Vehiculo vehiculo) {
        if (!List.of("TOYOTA", "PEUGEOT", "KIA").contains(vehiculo.getMarca())) {
            throw new IllegalArgumentException("Marca inválida. Solo TOYOTA, PEUGEOT o KIA");
        }
        if (!vehiculo.getModelo().matches("^[A-Z]{3}-\\d{3}$")) {
            throw new IllegalArgumentException("El modelo debe tener formato AAA-999");
        }
        if (vehiculo.getFecha_ingreso().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de ingreso debe ser menor a la fecha actual");
        }
        if (!vehiculo.getFecha_ingreso().isBefore(vehiculo.getFecha_salida())) {
            throw new IllegalArgumentException("La fecha de ingreso debe ser menor a la fecha de salida");
        }
        return vehiculoRepository.save(vehiculo);
    }

    @Override
    public List<Vehiculo> getAll() {
        return vehiculoRepository.findAll();
    }

    @Override
    public Vehiculo getById(Long id) {
        if (vehiculoRepository.existsById(id)) {
            return vehiculoRepository.findById(id).get();
        }
        return null;
    }

    @Override
    public Vehiculo update(Vehiculo vehiculo) {
        if (vehiculoRepository.findById(vehiculo.getVehiculoId()).isPresent()) {
            return vehiculoRepository.save(vehiculo);
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        if (vehiculoRepository.existsById(id)) {
            vehiculoRepository.deleteById(id);
        }
    }
}
