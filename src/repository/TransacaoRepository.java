package repository;

import domain.Transacao;
import domain.enums.CategoriaDespesa;
import domain.enums.TipoTransacao;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TransacaoRepository {

    private static final String ARQUIVO_CSV = "transacoes.csv";
    private static final String SEPARADOR = ";";

    public void salvar(Transacao transacao) {
        // O "true" no FileWriter ativa o modo append (não apaga o que já está no arquivo)
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO_CSV, true))) {
            String categoria = (transacao.getCategoria() == null) ? "N/A" : transacao.getCategoria().name();

            String linha = transacao.getTipo().name() + SEPARADOR
                    + transacao.getDescricao() + SEPARADOR
                    + transacao.getValor() + SEPARADOR
                    + transacao.getDate() + SEPARADOR
                    + categoria + SEPARADOR
                    + transacao.getNomeCartao();

            bw.write(linha);
            bw.newLine();
        } catch (IOException e) {
            throw new RuntimeException("Erro ao salvar transação no arquivo: " + e.getMessage());
        }
    }

    public List<Transacao> carregarTodas() {
        List<Transacao> transacoes = new ArrayList<>();
        Path path = Path.of(ARQUIVO_CSV);

        // Na primeira execução, o arquivo ainda não existe
        if (!Files.exists(path)) {
            return transacoes;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(ARQUIVO_CSV))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (linha.isBlank()) continue;

                String[] dados = linha.split(SEPARADOR);

                TipoTransacao tipo = TipoTransacao.valueOf(dados[0]);
                String descricao = dados[1];
                double valor = Double.parseDouble(dados[2]);
                LocalDate data = LocalDate.parse(dados[3]);
                CategoriaDespesa categoria = dados[4].equals("N/A")
                        ? null
                        : CategoriaDespesa.valueOf(dados[4]);
                String nomeCartao = dados[5];

                transacoes.add(new Transacao(descricao, valor, data, tipo, categoria, nomeCartao));
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao carregar transações do arquivo: " + e.getMessage());
        }

        return transacoes;
    }
}
