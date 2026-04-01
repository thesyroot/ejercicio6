package com.programacion4.unidad4ej6.feature.insumo.mappers;

import com.programacion4.unidad4ej6.feature.insumo.dtos.request.InsumoCreateDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.request.MovimientoStockDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.MovimientoStockResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import com.programacion4.unidad4ej6.feature.insumo.models.MovimientoStock;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
public class MovimientoStockMapper {
    public static MovimientoStock dtoToEntity(Insumo insumo, MovimientoStockDTO dto) {
        MovimientoStock stock = new MovimientoStock();

        stock.setCantidad(dto.getCantidad());
        stock.setTipo(dto.getTipo());
        stock.setInsumo(insumo);
        stock.setFecha(LocalDateTime.now());

        return stock;
    }

    public static MovimientoStockResponseDTO entityToDTO(MovimientoStock stock) {
        MovimientoStockResponseDTO dto = new MovimientoStockResponseDTO();

        dto.setCantidad(stock.getCantidad());
        dto.setTipo(stock.getTipo());
        dto.setFecha(dto.getFecha());

        return dto;
    }
}
