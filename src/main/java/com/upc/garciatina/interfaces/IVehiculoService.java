package com.upc.garciatina.interfaces;

import com.upc.garciatina.dtos.VehiculoDTO;
import com.upc.garciatina.entities.Vehiculo;

import java.util.List;

public interface IVehiculoService {
    public Vehiculo save(Vehiculo vehiculo);
    public List<Vehiculo> getAll();
    public Vehiculo getById(Long id);
    public Vehiculo update(Vehiculo vehiculo);
    public void delete(Long id);
}
