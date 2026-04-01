package com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain;

import com.programacion4.unidad4ej6.feature.insumo.dtos.request.MovimientoStockDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.request.PrecioUpdateDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;

import java.util.Optional;

public interface IInsumoUpdateService {

    public InsumoResponseDTO update(Optional<Insumo> insumo, PrecioUpdateDTO dto);

    public InsumoResponseDTO update(Optional<Insumo> insumo, MovimientoStockDTO dto);
}
