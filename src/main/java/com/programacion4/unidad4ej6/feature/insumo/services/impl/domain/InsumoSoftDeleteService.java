package com.programacion4.unidad4ej6.feature.insumo.services.impl.domain;

import com.programacion4.unidad4ej6.config.exceptions.BadRequestException;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IInsumoRepository;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoSoftDeleteService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class InsumoSoftDeleteService implements IInsumoSoftDeleteService {

    private final IInsumoRepository insumoRepository;

    @Override
    public void delete(long id) {
        Optional<Insumo> insumo = insumoRepository.findById(id);

        if (insumo.isEmpty()) throw new BadRequestException("No existe el insumo a actualizar");

        Insumo aux = insumo.get();
        aux.changeStatus();

        insumoRepository.save(aux);
    }
}
