package br.com.exercicios.demo.controllers;

import br.com.exercicios.demo.model.dtos.TemperaturaDTO;
import br.com.exercicios.demo.services.TemperaturaService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class TemperaturaController {
    private final TemperaturaService service;

    public TemperaturaController(TemperaturaService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String mostrarFormulario(Model model) {
        model.addAttribute("temperatura", new TemperaturaDTO());
        return "conversor";
    }

    @PostMapping("/converter")
    public String converter(@RequestParam String valor, @RequestParam String origem, @RequestParam String destino, Model model) {
        double converterValor = Double.parseDouble(valor);

         String resultado = service.converter(converterValor, origem, destino);
         TemperaturaDTO temperaturaDTO;
         temperaturaDTO= new TemperaturaDTO();
         temperaturaDTO.setValor(converterValor);

        model.addAttribute("temperatura", new TemperaturaDTO());

        if (resultado.contains("inválida")) {
             model.addAttribute("erro", resultado);
         } else {
             model.addAttribute("valor", valor);
             model.addAttribute("resultado", resultado);
         }
         return "conversor";
    }
}
