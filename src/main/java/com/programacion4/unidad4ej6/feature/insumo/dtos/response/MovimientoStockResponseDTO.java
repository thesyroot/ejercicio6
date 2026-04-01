package com.programacion4.unidad4ej6.feature.insumo.dtos.response;

import com.programacion4.unidad4ej6.feature.insumo.models.TipoMovimiento;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MovimientoStockResponseDTO {

    private Double cantidad;

    private TipoMovimiento tipo; // ENTRADA o SALIDA

    private LocalDateTime fecha;
}
