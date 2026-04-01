package com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain;

import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoDetailDTO;

public interface IInsumoGetService {

    public InsumoDetailDTO get(long id);

}
