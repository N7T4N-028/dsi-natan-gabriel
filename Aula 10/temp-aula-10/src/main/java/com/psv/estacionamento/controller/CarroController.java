// Controller para gerenciar operações com carros no estacionamento
package com.psv.estacionamento.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.psv.estacionamento.model.Carro;
import com.psv.estacionamento.service.CarroService;

import jakarta.validation.Valid;

/*
    Pesquisar -> GET    /api/carros
    Incluir   -> POST   /api/carros
    Alterar   -> PUT    /api/carros/{placa}
    Excluir   -> DELETE /api/carros/{placa}
*/
@RestController
@RequestMapping("/api/carros")
public class CarroController {

    private final CarroService service;

    public CarroController(CarroService service) {
        this.service = service;
    }

    @GetMapping
    public List<Carro> listarTodos() {
        return service.listarTodos();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Carro inserir(@Valid @RequestBody Carro carro) {
        return service.inserir(carro);
    }

    @PutMapping("/{placa}")
    public Carro alterar(@PathVariable String placa, @Valid @RequestBody Carro carro) {
        return service.alterar(placa, carro);
    }

    @DeleteMapping("/{placa}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable String placa) {
        service.excluir(placa);
    }
}
