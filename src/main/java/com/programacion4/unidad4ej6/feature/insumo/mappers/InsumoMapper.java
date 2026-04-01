package com.programacion4.unidad4ej6.feature.insumo.mappers;

import com.programacion4.unidad4ej6.feature.insumo.dtos.request.InsumoCreateDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoDetailDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.models.HistorialPrecio;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import lombok.AllArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
public class InsumoMapper {

    public static Insumo dtoToEntity(InsumoCreateDTO dto) {
        Insumo insumo = new Insumo();

        insumo.setNombre(dto.getNombre());
        insumo.setCodigoInterno(dto.getCodigoInterno());
        insumo.setStockActual(0.0);
        insumo.setActivo(true);
        insumo.setNombre(dto.getNombre());

        insumo.getHistorialPrecios().add(HistorialPrecioMapper.dtoToEntity(insumo, dto.getHistorialPrecios()));

        return insumo;
    }

    public static InsumoResponseDTO entityToDTO(Insumo insumo) {
        InsumoResponseDTO dto = new InsumoResponseDTO();

        dto.setNombre(insumo.getNombre());
        dto.setHistorialPrecios(insumo.getHistorialPrecios().stream().map(HistorialPrecioMapper::entityToDTO).toList());
        dto.setActivo(insumo.getActivo());
        dto.setStockActual(insumo.getStockActual());
        dto.setCodigoInterno(insumo.getCodigoInterno());
        dto.setMovimientosStock(insumo.getMovimientosStock().stream().map(MovimientoStockMapper::entityToDTO).toList());

        return dto;
    }

    public static InsumoDetailDTO entityToDTOD(Insumo insumo) {
        InsumoDetailDTO dto = new InsumoDetailDTO();

        dto.setId(insumo.getId());
        dto.setCodigoInterno(insumo.getCodigoInterno());
        dto.setNombre(insumo.getNombre());

        dto.setStockActual(insumo.getStockActual());

        dto.setPrecioActual(insumo.getHistorialPrecios().getLast().getPrecio());

        List<HistorialPrecio> lista = insumo.getHistorialPrecios();
        lista.subList(lista.size() - 5, lista.size()).stream().map(lista::add);

        return dto;
    }

}
