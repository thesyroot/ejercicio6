package com.programacion4.unidad4ej6.feature.insumo.mappers;

import com.programacion4.unidad4ej6.feature.insumo.dtos.request.HistorialPrecioCreateDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.request.InsumoCreateDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.request.PrecioUpdateDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.HistorialPrecioResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.models.HistorialPrecio;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;


@AllArgsConstructor
public class HistorialPrecioMapper {
    public static HistorialPrecio dtoToEntity(Insumo insumo, HistorialPrecioCreateDTO dto) {
        HistorialPrecio precios = new HistorialPrecio();

        precios.setPrecio(dto.getPrecio());
        precios.setInsumo(insumo);
        precios.setFechaEntradaVigencia(LocalDateTime.now());

        return precios;
    }

    public static HistorialPrecio dtoToEntity(Insumo insumo, PrecioUpdateDTO dto) {
        HistorialPrecio precios = new HistorialPrecio();

        precios.setPrecio(dto.getPrecio());
        precios.setInsumo(insumo);
        precios.setFechaEntradaVigencia(LocalDateTime.now());

        return precios;
    }

    public static HistorialPrecioResponseDTO entityToDTO(HistorialPrecio precios) {
        HistorialPrecioResponseDTO dto = new HistorialPrecioResponseDTO();

        dto.setPrecio(precios.getPrecio());
        dto.setFechaEntradaVigencia(precios.getFechaEntradaVigencia());

        return dto;
    }
}
