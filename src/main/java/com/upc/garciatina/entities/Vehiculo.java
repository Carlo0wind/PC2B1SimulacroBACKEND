package com.upc.garciatina.entities;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Vehiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long vehiculoId;
    @Column(nullable = false)
    public String marca;
    @Column(nullable = false)
    public String modelo;
    @NotNull
    public Double kilometraje;
    @Column(nullable = false)
    public String descripcion_servicio;
    @Column(nullable = false)
    public LocalDate fecha_ingreso;
    @Column(nullable = false)
    public LocalDate fecha_salida;
}
