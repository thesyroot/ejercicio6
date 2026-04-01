package com.programacion4.unidad4ej6.feature.insumo.controllers.get;

import com.programacion4.unidad4ej6.config.BaseResponse;
import com.programacion4.unidad4ej6.feature.insumo.dtos.request.InsumoCreateDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoDetailDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoCreateService;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoGetService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/insumos")
@AllArgsConstructor
public class InsumoGetController {
    private final IInsumoGetService insumoGetService;

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<InsumoDetailDTO>> get(
            @PathVariable Long id
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                BaseResponse.ok(
                        insumoGetService.get(id),
                        "LISTADO EXITOSAMENTE"
                )
        );
    }
}
