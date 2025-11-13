package com.example.instrument.mapper;

import com.example.instrument.dto.InstrumentDTO;
import com.example.instrument.model.Instrument;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-13T19:14:05+0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.5 (Oracle Corporation)"
)
@Component
public class InstrumentMapperImpl implements InstrumentMapper {

    @Override
    public InstrumentDTO toDto(Instrument entity) {
        if ( entity == null ) {
            return null;
        }

        InstrumentDTO instrumentDTO = new InstrumentDTO();

        instrumentDTO.setId( entity.getId() );
        instrumentDTO.setName( entity.getName() );
        instrumentDTO.setType( entity.getType() );
        instrumentDTO.setBrand( entity.getBrand() );
        instrumentDTO.setConditionStatus( entity.getConditionStatus() );
        instrumentDTO.setPrice( entity.getPrice() );

        return instrumentDTO;
    }

    @Override
    public Instrument toEntity(InstrumentDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Instrument instrument = new Instrument();

        instrument.setId( dto.getId() );
        instrument.setName( dto.getName() );
        instrument.setType( dto.getType() );
        instrument.setBrand( dto.getBrand() );
        instrument.setConditionStatus( dto.getConditionStatus() );
        instrument.setPrice( dto.getPrice() );

        return instrument;
    }
}
