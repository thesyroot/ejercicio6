package com.programacion4.unidad4ej6.feature.insumo.services.impl.domain;

import com.programacion4.unidad4ej6.config.exceptions.BadRequestException;
import com.programacion4.unidad4ej6.feature.insumo.dtos.request.MovimientoStockDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.request.PrecioUpdateDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.mappers.HistorialPrecioMapper;
import com.programacion4.unidad4ej6.feature.insumo.mappers.InsumoMapper;
import com.programacion4.unidad4ej6.feature.insumo.mappers.MovimientoStockMapper;
import com.programacion4.unidad4ej6.feature.insumo.models.HistorialPrecio;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import com.programacion4.unidad4ej6.feature.insumo.models.TipoMovimiento;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IInsumoRepository;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoUpdateService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@AllArgsConstructor
public class InsumoUpdateService implements IInsumoUpdateService {

    private final IInsumoRepository insumoRepository;

    @Override
    public InsumoResponseDTO update(Optional<Insumo> insumo, PrecioUpdateDTO dto) {
        if (insumo.isEmpty()) throw new BadRequestException("No existe el insumo a actualizar");

        Insumo insumoAux = insumo.get();
        List<HistorialPrecio> precios = insumoAux.getHistorialPrecios();

        if(!Objects.equals(precios.getLast().getPrecio(), dto.getPrecio())){
            precios.add(HistorialPrecioMapper.dtoToEntity(insumoAux, dto));
        }

        insumoRepository.save(insumoAux);

        return InsumoMapper.entityToDTO(insumoAux);
    }

    @Override
    public InsumoResponseDTO update(Optional<Insumo> insumo, MovimientoStockDTO dto) {
        if (insumo.isEmpty()) throw new BadRequestException("No existe el insumo a actualizar");

        Insumo insumoAux = insumo.get();

        if(dto.getTipo() == TipoMovimiento.ENTRADA){
            insumoAux.setStockActual(insumoAux.getStockActual() + dto.getCantidad());
            insumoAux.getMovimientosStock().add(MovimientoStockMapper.dtoToEntity(insumoAux, dto));
        }else{
            if(insumoAux.getStockActual() >= dto.getCantidad()){
                insumoAux.setStockActual(insumoAux.getStockActual() - dto.getCantidad());
                insumoAux.getMovimientosStock().add(MovimientoStockMapper.dtoToEntity(insumoAux, dto));
            }else{
                throw new BadRequestException("No es posible realizar una salida de stock porque supera el stock actual");
            }
        }

        insumoRepository.save(insumoAux);

        return InsumoMapper.entityToDTO(insumoAux);
    }
}
