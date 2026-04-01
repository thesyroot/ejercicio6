package com.programacion4.unidad4ej6.feature.insumo.controllers.patch;

import com.programacion4.unidad4ej6.config.BaseResponse;
import com.programacion4.unidad4ej6.feature.insumo.dtos.request.MovimientoStockDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.request.PrecioUpdateDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IInsumoRepository;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoUpdateService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/insumos")
@AllArgsConstructor
public class InsumoPatchController {

    private final IInsumoUpdateService insumoUpdateService;

    private final IInsumoRepository insumoRepository;

    @PatchMapping("/{id}/precio")
    public ResponseEntity<BaseResponse<InsumoResponseDTO>> updatePrecio(
            @PathVariable Long id,
            @Valid @RequestBody PrecioUpdateDTO dto
    ) {
        return ResponseEntity.ok(
                BaseResponse.ok(
                        insumoUpdateService.update(insumoRepository.findById(id),dto),
                        "ACTUALIZADO EXITOSAMENTE"
                )
        );
    }

    @PatchMapping("/{id}/stock")
    public ResponseEntity<BaseResponse<InsumoResponseDTO>> updateStock(
            @PathVariable Long id,
            @Valid @RequestBody MovimientoStockDTO dto
    ) {
        return ResponseEntity.ok(
                BaseResponse.ok(
                        insumoUpdateService.update(insumoRepository.findById(id), dto),
                        "ACTUALIZADO EXITOSAMENTE"
                )
        );
    }
}
