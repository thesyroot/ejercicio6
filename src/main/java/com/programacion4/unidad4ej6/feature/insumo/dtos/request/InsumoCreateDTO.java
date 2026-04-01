package com.programacion4.unidad4ej6.feature.insumo.dtos.request;

import com.programacion4.unidad4ej6.feature.insumo.models.HistorialPrecio;
import com.programacion4.unidad4ej6.feature.insumo.models.MovimientoStock;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InsumoCreateDTO {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 50)
    private String nombre;

    @NotBlank(message = "El codigo interno es obligatorio")
    @Pattern(regexp = "^LUMI-\\d{4}$")
    private String codigoInterno;

    @NotEmpty(message = "Debe contar con un precio inicial")
    private HistorialPrecioCreateDTO historialPrecios;
}
