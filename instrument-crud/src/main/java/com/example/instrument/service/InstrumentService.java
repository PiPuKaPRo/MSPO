package com.example.instrument.service;

import com.example.instrument.dto.InstrumentDTO;
import com.example.instrument.exception.InstrumentNotFoundException;
import com.example.instrument.exception.InstrumentValidationException;
import com.example.instrument.mapper.InstrumentMapper;
import com.example.instrument.model.Instrument;
import com.example.instrument.repo.InstrumentRepository;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstrumentService {

    private final InstrumentRepository repo;
    private final InstrumentMapper mapper;

    public InstrumentService(InstrumentRepository repo) {
        this.repo = repo;
        this.mapper = Mappers.getMapper(InstrumentMapper.class);
    }

    public List<InstrumentDTO> findAll() {
        return repo.findAll().stream().map(mapper::toDto).toList();
    }

    public InstrumentDTO findById(Long id) {
        Instrument instrument = repo.findById(id)
                .orElseThrow(() -> new InstrumentNotFoundException("Инструмент с ID " + id + " не найден"));
        return mapper.toDto(instrument);
    }

    public InstrumentDTO create(InstrumentDTO dto) {
        validate(dto);
        Instrument saved = repo.save(mapper.toEntity(dto));
        return mapper.toDto(saved);
    }

    public InstrumentDTO update(Long id, InstrumentDTO dto) {
        Instrument existing = repo.findById(id)
                .orElseThrow(() -> new InstrumentNotFoundException("Инструмент с ID " + id + " не найден"));
        validate(dto);
        existing.setName(dto.getName());
        existing.setType(dto.getType());
        existing.setBrand(dto.getBrand());
        existing.setConditionStatus(dto.getConditionStatus());
        existing.setPrice(dto.getPrice());
        return mapper.toDto(repo.save(existing));
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new InstrumentNotFoundException("Инструмент с ID " + id + " не найден");
        }
        repo.deleteById(id);
    }

    private void validate(InstrumentDTO dto) {
        if (dto.getName() == null || dto.getName().isBlank()) {
            throw new InstrumentValidationException("Название инструмента обязательно");
        }
        if (dto.getPrice() != null && dto.getPrice() < 0) {
            throw new InstrumentValidationException("Цена не может быть отрицательной");
        }
    }
}
