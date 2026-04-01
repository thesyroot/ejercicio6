package com.programacion4.unidad4ej6.feature.insumo.dtos.request;

import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistorialPrecioCreateDTO {

    @NotNull(message = "El precio inical es obligatorio")
    @DecimalMin(value = "0.0")
    private Double precio;
}
