package com.programacion4.unidad4ej6.feature.insumo.services.impl.domain;

import com.programacion4.unidad4ej6.config.exceptions.BadRequestException;
import com.programacion4.unidad4ej6.feature.insumo.dtos.request.InsumoCreateDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.mappers.InsumoMapper;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IInsumoRepository;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoCreateService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class InsumoCreateService implements IInsumoCreateService {

    private final IInsumoRepository insumoRepository;

    @Override
    public InsumoResponseDTO create(InsumoCreateDTO dto) {

        if (insumoRepository.existsByCodigoInterno(dto.getCodigoInterno())) throw new BadRequestException("El codigo de insumo se ve repetido en la BD");

        Insumo insumo = InsumoMapper.dtoToEntity(dto);

        insumoRepository.save(insumo);

        return InsumoMapper.entityToDTO(insumo);
    }
}
