package com.programacion4.unidad4ej6.feature.insumo.controllers.delete;

import com.programacion4.unidad4ej6.config.BaseResponse;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoDetailDTO;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoSoftDeleteService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/insumos")
@AllArgsConstructor
public class InsumoDeleteController {
    private final IInsumoSoftDeleteService insumoSoftDeleteService;

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Object>> delete(
            @PathVariable Long id
    ) {
        insumoSoftDeleteService.delete(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(
                BaseResponse.ok(
                        null,
                        "ELIMINADO EXITOSAMENTE"
                )
        );
    }
}
