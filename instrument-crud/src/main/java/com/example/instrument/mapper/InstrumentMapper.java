package com.example.instrument.mapper;

import com.example.instrument.dto.InstrumentDTO;
import com.example.instrument.model.Instrument;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;


@Mapper(componentModel = "spring")
public interface InstrumentMapper {
    InstrumentDTO toDto(Instrument entity);
    Instrument toEntity(InstrumentDTO dto);
}
