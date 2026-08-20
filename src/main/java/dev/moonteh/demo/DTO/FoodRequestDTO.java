package dev.moonteh.demo.DTO;

import dev.moonteh.demo.enums.FoodCategory;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor

public class FoodRequestDTO {
    private  String nome;
    private FoodCategory categoria;
    private int quantidade;
    private LocalDateTime validade;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public FoodCategory getCategoria() {
        return categoria;
    }

    public void setCategoria(FoodCategory categoria) {
        this.categoria = categoria;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public LocalDateTime getValidade() {
        return validade;
    }

    public void setValidade(LocalDateTime validade) {
        this.validade = validade;
    }
}


