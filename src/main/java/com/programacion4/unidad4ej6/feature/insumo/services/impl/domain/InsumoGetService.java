package com.programacion4.unidad4ej6.feature.insumo.services.impl.domain;

import com.programacion4.unidad4ej6.config.exceptions.BadRequestException;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoDetailDTO;
import com.programacion4.unidad4ej6.feature.insumo.mappers.HistorialPrecioMapper;
import com.programacion4.unidad4ej6.feature.insumo.mappers.InsumoMapper;
import com.programacion4.unidad4ej6.feature.insumo.models.HistorialPrecio;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IInsumoRepository;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoGetService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@AllArgsConstructor
public class InsumoGetService implements IInsumoGetService {

    private final IInsumoRepository insumoRepository;

    @Override
    public InsumoDetailDTO get(long id) {
        Optional<Insumo> insumo = insumoRepository.findById(id);

        if (insumo.isEmpty()) throw new BadRequestException("No existe el insumo a actualizar");

        return InsumoMapper.entityToDTOD(insumo.get());
    }
}
