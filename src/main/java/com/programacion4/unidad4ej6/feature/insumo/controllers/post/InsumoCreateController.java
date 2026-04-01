package com.programacion4.unidad4ej6.feature.insumo.controllers.post;

import com.programacion4.unidad4ej6.config.BaseResponse;
import com.programacion4.unidad4ej6.feature.insumo.dtos.request.InsumoCreateDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoCreateService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/insumos")
@AllArgsConstructor
public class InsumoCreateController {

    private final IInsumoCreateService insumoCreateService;

    @PostMapping
    public ResponseEntity<BaseResponse<InsumoResponseDTO>> create(
            @Valid @RequestBody InsumoCreateDTO dto
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                BaseResponse.ok(
                    insumoCreateService.create(dto),
                    "CREADO EXITOSAMENTE"
                )
        );
    }

}
