package com.upc.garciatina.dtos;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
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
public class VehiculoDTO {
    public Long vehiculoId;
    @NotBlank
    public String marca;
    @NotBlank
    public String modelo;
    @NotNull
    public Double kilometraje;
    @NotBlank
    public String descripcion_servicio;
    @NotNull
    public LocalDate fecha_ingreso;
    @NotNull
    public LocalDate fecha_salida;
}
