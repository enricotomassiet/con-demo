package com.example.concessionario.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.concessionario.model.Automobile;
import com.example.concessionario.repository.AutomobileRepository;

@Service
public class AutomobileService {

    private final AutomobileRepository repository;

    public AutomobileService(AutomobileRepository repository) {
        this.repository = repository;
    }

    public List<Automobile> trovaTutte() {
        return repository.findAll();
    }

    public Optional<Automobile> trovaPerId(Long id) {
        return repository.findById(id);
    }

    public List<Automobile> trovaPerCategoria(String categoria) {
        return repository.findByCategoriaIgnoreCase(categoria);
    }

    public List<Automobile> trovaPerMarca(String marca) {
        return repository.findByMarcaContainingIgnoreCase(marca);
    }

    public double calcolaPrezzoMedio() {
        List<Automobile> automobili = repository.findAll();
        double somma = 0;

        for (Automobile automobile : automobili) {
            somma += automobile.getPrezzo();
        }

        if (automobili.isEmpty()) {
            return 0;
        }

        return somma / automobili.size();
    }

    public Optional<Automobile> trovaMenoCara() {
        List<Automobile> automobili = repository.findAll();

        if (automobili.isEmpty()) {
            return Optional.empty();
        }

        Automobile menoCara = automobili.get(0);

        for (Automobile automobile : automobili) {
            if (automobile.getPrezzo() < menoCara.getPrezzo()) {
                menoCara = automobile;
            }
        }

        return Optional.of(menoCara);
    }

    public Optional<Automobile> trovaPiuCara() {
        List<Automobile> automobili = repository.findAll();

        if (automobili.isEmpty()) {
            return Optional.empty();
        }

        Automobile piuCara = automobili.get(0);

        for (Automobile automobile : automobili) {
            if (automobile.getPrezzo() > piuCara.getPrezzo()) {
                piuCara = automobile;
            }
        }

        return Optional.of(piuCara);
    }

    public Optional<Automobile> trovaPiuRecente() {
        List<Automobile> automobili = repository.findAll();

        if (automobili.isEmpty()) {
            return Optional.empty();
        }

        Automobile piuRecente = automobili.get(0);

        for (Automobile automobile : automobili) {
            if (automobile.getAnno() > piuRecente.getAnno()) {
                piuRecente = automobile;
            }
        }

        return Optional.of(piuRecente);
    }
}
