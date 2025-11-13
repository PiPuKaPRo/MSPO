package com.example.instrument.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InstrumentNotFoundException.class)
    public String handleNotFound(InstrumentNotFoundException ex, Model model) {
        model.addAttribute("errorTitle", "Инструмент не найден");
        model.addAttribute("errorMessage", ex.getMessage());
        return "error";
    }

    @ExceptionHandler(InstrumentValidationException.class)
    public String handleValidation(InstrumentValidationException ex, Model model) {
        model.addAttribute("errorTitle", "Ошибка валидации");
        model.addAttribute("errorMessage", ex.getMessage());
        return "error";
    }

    @ExceptionHandler(Exception.class)
    public String handleOther(Exception ex, Model model) {
        model.addAttribute("errorTitle", "Неожиданная ошибка");
        model.addAttribute("errorMessage", ex.getMessage());
        return "error";
    }
}
