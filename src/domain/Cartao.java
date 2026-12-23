package domain;

import domain.enums.CategoriaDespesa;
import exception.ValorInvalidoException;

import java.time.LocalDate;

public abstract class Cartao {
    protected String nome;
    protected double saldo;

    public Cartao(String nome, double saldo) {
        if (saldo < 0){
            throw new ValorInvalidoException("Valor inserido está inválido!!");
        }
        this.saldo = saldo;
        this.nome = nome;
    }

    public void registrarReceita(double valor){
        if (valor <= 0 ){
            throw new ValorInvalidoException("Valor de Recarga inválido!");
        }else {
            saldo += valor;
        }
    }

    public abstract void registrarGasto(double valor, String descricao, CategoriaDespesa categoria, LocalDate date);

    public double getSaldo() {
        return saldo;
    }

    public String getNome() {
        return nome;
    }
}
