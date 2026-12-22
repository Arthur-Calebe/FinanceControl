package domain;

import exception.ValorInvalidoException;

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


}
