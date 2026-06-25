package com.example.concessionario.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.concessionario.model.Automobile;
import com.example.concessionario.service.AutomobileService;

@RestController
@RequestMapping("/api/automobili")
@CrossOrigin(origins = "http://localhost:4200")
public class AutomobileController {

    private final AutomobileService service;

    public AutomobileController(AutomobileService service) {
        this.service = service;
    }

    @GetMapping
    public List<Automobile> trovaTutte() {
        return service.trovaTutte();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Automobile> trovaPerId(@PathVariable Long id) {
        return service.trovaPerId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/categoria/{categoria}")
    public List<Automobile> trovaPerCategoria(@PathVariable String categoria) {
        return service.trovaPerCategoria(categoria);
    }

    @GetMapping("/marca")
    public List<Automobile> trovaPerMarca(@RequestParam String nome) {
        return service.trovaPerMarca(nome);
    }

    @GetMapping("/prezzo-medio")
    public Map<String, Double> prezzoMedio() {
        return Map.of("prezzoMedio", service.calcolaPrezzoMedio());
    }

    @GetMapping("/meno-cara")
    public ResponseEntity<Automobile> menoCara() {
        return service.trovaMenoCara()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/piu-cara")
    public ResponseEntity<Automobile> piuCara() {
        return service.trovaPiuCara()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/piu-recente")
    public ResponseEntity<Automobile> piuRecente() {
        return service.trovaPiuRecente()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
