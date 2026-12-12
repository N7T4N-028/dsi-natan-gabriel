// Entidade que representa um carro no sistema de estacionamento.
package com.psv.estacionamento.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "carro")
public class Carro {

    @Id
    @Column(name = "placa", length = 7, nullable = false)
    @NotBlank(message = "A placa é obrigatória.")
    @Size(max = 7, message = "A placa deve ter no máximo 7 caracteres.")
    private String placa;

    @Column(name = "cor", length = 20)
    @Size(max = 20, message = "A cor deve ter no máximo 20 caracteres.")
    private String cor;

    @Column(name = "descricao", length = 100)
    @Size(max = 100, message = "A descrição deve ter no máximo 100 caracteres.")
    private String descricao;

    public Carro() {
    }

    public Carro(String placa, String cor, String descricao) {
        this.placa = placa;
        this.cor = cor;
        this.descricao = descricao;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
