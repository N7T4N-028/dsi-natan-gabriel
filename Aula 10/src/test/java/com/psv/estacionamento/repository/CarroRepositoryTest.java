// Testes para o repositório de carros
package com.psv.estacionamento.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.psv.estacionamento.model.Carro;

@DataJpaTest
class CarroRepositoryTest {

    @Autowired
    private CarroRepository repository;

    @Test
    void inserirEListar() {
        repository.save(new Carro("JKK1900", "Azul", "Carro 1"));
        repository.save(new Carro("JKE2013", "Preto", "Carro 2"));

        assertEquals(2, repository.findAll().size());
    }

    @Test
    void alterar() {
        repository.save(new Carro("JKL2897", "Verde", "Carro 3"));

        Carro c = repository.findById("JKL2897").orElseThrow();
        c.setCor("Amarelo");
        repository.save(c);

        assertEquals("Amarelo", repository.findById("JKL2897").orElseThrow().getCor());
    }

    @Test
    void excluir() {
        repository.save(new Carro("JKL2897", "Verde", "Carro 3"));
        assertTrue(repository.existsById("JKL2897"));

        repository.deleteById("JKL2897");

        assertFalse(repository.existsById("JKL2897"));
    }
}
