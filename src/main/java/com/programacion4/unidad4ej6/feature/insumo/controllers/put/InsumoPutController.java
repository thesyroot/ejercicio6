package com.programacion4.unidad4ej6.feature.insumo.controllers.put;

import com.programacion4.unidad4ej6.config.BaseResponse;
import com.programacion4.unidad4ej6.feature.insumo.dtos.request.PrecioUpdateDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IInsumoRepository;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoSoftDeleteService;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoUpdateService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/insumos")
@AllArgsConstructor
public class InsumoPutController {

    private final IInsumoSoftDeleteService insumoSoftDeleteService;

    @PutMapping("/{id}/recovery")
    public ResponseEntity<BaseResponse<Object>> recovery(
            @PathVariable Long id
    ) {
        insumoSoftDeleteService.delete(id);

        return ResponseEntity.ok(
                BaseResponse.ok(
                        null,
                        "RECUPERADO EXITOSAMENTE"
                )
        );
    }
}
