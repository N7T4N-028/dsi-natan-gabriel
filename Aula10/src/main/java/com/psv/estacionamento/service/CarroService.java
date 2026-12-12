// Serviço que contém as regras de negócio para o CRUD de carros.
package com.psv.estacionamento.service;

import java.util.List;
import java.util.Locale;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.psv.estacionamento.model.Carro;
import com.psv.estacionamento.repository.CarroRepository;

@Service
public class CarroService {

    private final CarroRepository repository;

    public CarroService(CarroRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Carro> listarTodos() {
        return repository.findAll();
    }

    @Transactional
    public Carro inserir(Carro carro) {
        String placa = normalizar(carro.getPlaca());
        if (repository.existsById(placa)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Já existe um veículo com a placa " + placa + ".");
        }
        carro.setPlaca(placa);
        return repository.save(carro);
    }

    @Transactional
    public Carro alterar(String placa, Carro dados) {
        String chave = normalizar(placa);
        Carro existente = repository.findById(chave)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Veículo " + chave + " não encontrado."));
        // a placa (chave primária) não pode ser alterada
        existente.setCor(dados.getCor());
        existente.setDescricao(dados.getDescricao());
        return repository.save(existente);
    }

    @Transactional
    public void excluir(String placa) {
        String chave = normalizar(placa);
        if (!repository.existsById(chave)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Veículo " + chave + " não encontrado.");
        }
        repository.deleteById(chave);
    }

    private String normalizar(String placa) {
        return placa == null ? "" : placa.trim().toUpperCase(Locale.ROOT);
    }
}
