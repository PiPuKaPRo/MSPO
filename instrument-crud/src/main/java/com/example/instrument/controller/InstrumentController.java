package com.example.instrument.controller;

import com.example.instrument.dto.InstrumentDTO;
import com.example.instrument.service.InstrumentService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/instruments")
public class InstrumentController {

    private final InstrumentService service;

    @Autowired
    public InstrumentController(InstrumentService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("instruments", service.findAll());
        model.addAttribute("instrument", new InstrumentDTO());
        return "instrument_form";
    }

    @PostMapping
    public String create(@ModelAttribute InstrumentDTO dto) {
        service.create(dto);
        return "redirect:/instruments";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("instrument", service.findById(id));
        model.addAttribute("instruments", service.findAll());
        return "instrument_form";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute InstrumentDTO dto) {
        service.update(id, dto);
        return "redirect:/instruments";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/instruments";
    }
}
