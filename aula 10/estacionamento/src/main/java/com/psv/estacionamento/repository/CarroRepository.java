// Repositório para a entidade Carro
package com.psv.estacionamento.repository;

import com.psv.estacionamento.model.Carro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarroRepository extends JpaRepository<Carro, String> {
}
