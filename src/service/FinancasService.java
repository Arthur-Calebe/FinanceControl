package service;

import domain.Cartao;
import domain.Transacao;
import domain.enums.CategoriaDespesa;
import domain.enums.TipoTransacao;
import exception.ValorInvalidoException;
import repository.TransacaoRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FinancasService {
    private final List<Cartao> cartoes = new ArrayList<>();
    private final List<Transacao> transacoes;
    private final TransacaoRepository transacaoRepository;

    public FinancasService() {
        this.transacaoRepository = new TransacaoRepository();
        this.transacoes = this.transacaoRepository.carregarTodas();
    }

    public void adicionarCartao(Cartao cartao){
        if (cartao == null){
            throw new ValorInvalidoException("Cartão inválido!");
        }
        this.cartoes.add(cartao);
    }

    public Cartao buscarCartaoPorNome(String nome) {
        for (Cartao cartao : this.cartoes) {
            if (cartao.getNome().equalsIgnoreCase(nome)) {
                return cartao;
            }
        }
        throw new IllegalArgumentException("Cartão não encontrado: " + nome);
    }

    public void registrarReceita(String nomeCartao, double valor, String descricao, LocalDate data) {
        Cartao cartao = buscarCartaoPorNome(nomeCartao);
        cartao.registrarReceita(valor);

        Transacao transacao = new Transacao(descricao, valor, data, TipoTransacao.RECEITA, null, cartao.getNome());
        this.transacoes.add(transacao);
        this.transacaoRepository.salvar(transacao);
    }

    public void registrarGasto(String nomeCartao, double valor, String descricao, CategoriaDespesa categoria, LocalDate data) {
        Cartao cartao = buscarCartaoPorNome(nomeCartao);
        cartao.registrarGasto(valor, descricao, categoria, data);

        Transacao transacao = new Transacao(
                descricao,
                valor,
                data,
                TipoTransacao.DESPESA,
                categoria,
                cartao.getNome()
        );
        this.transacoes.add(transacao);
        this.transacaoRepository.salvar(transacao);
    }

    public List<Cartao> listarCartoes() {
        return new ArrayList<>(this.cartoes);
    }

    public List<Transacao> listarTransacoes() {
        return new ArrayList<>(this.transacoes);
    }

    public List<Transacao> filtrarTransacoesPorMes(int mes, int ano) {
        List<Transacao> filtradas = new ArrayList<>();
        for (Transacao t : this.transacoes) {
            if (t.getDate().getMonthValue() == mes && t.getDate().getYear() == ano) {
                filtradas.add(t);
            }
        }
        return filtradas;
    }
}