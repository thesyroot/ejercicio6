package com.programacion4.unidad4ej6.feature.insumo.dtos.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InsumoResponseDTO {

    private String nombre;

    private String codigoInterno;

    private Double stockActual;

    private Boolean activo;

    private List<HistorialPrecioResponseDTO> historialPrecios;

    private List<MovimientoStockResponseDTO> movimientosStock;

}
