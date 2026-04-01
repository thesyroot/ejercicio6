package com.programacion4.unidad4ej6.feature.insumo.dtos.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InsumoDetailDTO {
    private long id;

    private String nombre;

    private String codigoInterno;

    private Double stockActual;

    private double precioActual;

    private List<HistorialPrecioResponseDTO> historialPrecios;
}
