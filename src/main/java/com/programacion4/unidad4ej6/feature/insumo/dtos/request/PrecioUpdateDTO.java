package com.programacion4.unidad4ej6.feature.insumo.dtos.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PrecioUpdateDTO {

    @DecimalMin(value = "0.0")
    private Double precio;
}
