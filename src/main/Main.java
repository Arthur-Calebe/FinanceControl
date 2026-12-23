package main;

import domain.Cartao;
import domain.CartaoCredito;
import domain.CartaoDebito;
import domain.Transacao;
import domain.ValeAlimentacao;
import domain.enums.CategoriaDespesa;
import service.FinancasService;
import util.DataUtil;
import util.ValidadorUtil;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FinancasService service = new FinancasService();

        int opcao = -1;

        while (opcao != 0) {
            exibirMenu();
            opcao = lerInteiro(scanner, "Escolha uma opção: ");

            try {
                switch (opcao) {
                    case 1 -> cadastrarCartao(scanner, service);
                    case 2 -> registrarReceita(scanner, service);
                    case 3 -> registrarGasto(scanner, service);
                    case 4 -> listarCartoes(service);
                    case 5 -> listarTransacoes(service);
                    case 6 -> filtrarPorMes(scanner, service);
                    case 0 -> System.out.println("Encerrando o FinanceControl. Até mais!");
                    default -> System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (RuntimeException e) {
                System.out.println("Erro: " + e.getMessage());
            }

            System.out.println();
        }

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("========== FINANCE CONTROL ==========");
        System.out.println("1 - Cadastrar cartão");
        System.out.println("2 - Registrar receita");
        System.out.println("3 - Registrar gasto");
        System.out.println("4 - Listar cartões");
        System.out.println("5 - Listar todas as transações");
        System.out.println("6 - Filtrar transações por mês/ano");
        System.out.println("0 - Sair");
        System.out.println("=====================================");
    }

    private static void cadastrarCartao(Scanner scanner, FinancasService service) {
        System.out.println("Tipo de cartão:");
        System.out.println("1 - Débito");
        System.out.println("2 - Crédito");
        System.out.println("3 - Vale Alimentação");

        int tipo = lerInteiro(scanner, "Escolha o tipo: ");
        String nome = lerTexto(scanner, "Nome do cartão: ");

        switch (tipo) {
            case 1 -> {
                double saldo = lerDouble(scanner, "Saldo inicial: ");
                service.adicionarCartao(new CartaoDebito(nome, saldo));
            }
            case 2 -> {
                double limite = lerDouble(scanner, "Limite total: ");
                int diaFechamento = lerInteiro(scanner, "Dia de fechamento da fatura: ");
                service.adicionarCartao(new CartaoCredito(nome, limite, diaFechamento));
            }
            case 3 -> {
                double saldo = lerDouble(scanner, "Saldo inicial: ");
                service.adicionarCartao(new ValeAlimentacao(nome, saldo));
            }
            default -> {
                System.out.println("Tipo de cartão inválido.");
                return;
            }
        }

        System.out.println("Cartão cadastrado com sucesso!");
    }

    private static void registrarReceita(Scanner scanner, FinancasService service) {
        String nomeCartao = lerTexto(scanner, "Nome do cartão: ");
        String descricao = lerTexto(scanner, "Descrição da receita: ");
        double valor = lerDouble(scanner, "Valor: ");
        LocalDate data = lerData(scanner, "Data (dd/MM/yyyy): ");

        service.registrarReceita(nomeCartao, valor, descricao, data);
        System.out.println("Receita registrada com sucesso!");
    }

    private static void registrarGasto(Scanner scanner, FinancasService service) {
        String nomeCartao = lerTexto(scanner, "Nome do cartão: ");
        String descricao = lerTexto(scanner, "Descrição do gasto: ");
        double valor = lerDouble(scanner, "Valor: ");
        CategoriaDespesa categoria = lerCategoria(scanner);
        LocalDate data = lerData(scanner, "Data (dd/MM/yyyy): ");

        service.registrarGasto(nomeCartao, valor, descricao, categoria, data);
        System.out.println("Gasto registrado com sucesso!");
    }

    private static void listarCartoes(FinancasService service) {
        List<Cartao> cartoes = service.listarCartoes();
        if (cartoes.isEmpty()) {
            System.out.println("Nenhum cartão cadastrado.");
            return;
        }

        System.out.println("--- Cartões Cadastrados ---");
        for (Cartao c : cartoes) {
            System.out.printf("- %s (%s) | Saldo: R$ %.2f%n",
                    c.getNome(),
                    c.getClass().getSimpleName(),
                    c.getSaldo());
        }
    }

    private static void listarTransacoes(FinancasService service) {
        List<Transacao> transacoes = service.listarTransacoes();
        if (transacoes.isEmpty()) {
            System.out.println("Nenhuma transação registrada.");
            return;
        }

        System.out.println("--- Extrato de Transações ---");
        for (Transacao t : transacoes) {
            System.out.println(t);
        }
    }

    private static void filtrarPorMes(Scanner scanner, FinancasService service) {
        int mes = lerInteiro(scanner, "Mês (1 a 12): ");
        int ano = lerInteiro(scanner, "Ano (ex.: 2026): ");

        List<Transacao> filtradas = service.filtrarTransacoesPorMes(mes, ano);
        if (filtradas.isEmpty()) {
            System.out.println("Nenhuma transação encontrada para " + mes + "/" + ano + ".");
            return;
        }

        System.out.println("--- Transações de " + mes + "/" + ano + " ---");
        for (Transacao t : filtradas) {
            System.out.println(t);
        }
    }

    // --- Métodos auxiliares de leitura ---

    private static int lerInteiro(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    private static double lerDouble(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();
            if (ValidadorUtil.isValorValido(entrada)) {
                return Double.parseDouble(entrada.replace(",", "."));
            }
            System.out.println("Valor inválido. Use apenas números positivos (ex.: 150 ou 150,50).");
        }
    }

    private static String lerTexto(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine();
            if (ValidadorUtil.isTextoValido(entrada)) {
                return entrada.trim();
            }
            System.out.println("Texto inválido. Digite pelo menos 2 caracteres.");
        }
    }

    private static LocalDate lerData(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();
            try {
                return DataUtil.converter(entrada);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static CategoriaDespesa lerCategoria(Scanner scanner) {
        CategoriaDespesa[] categorias = CategoriaDespesa.values();
        System.out.println("Categorias disponíveis:");
        for (int i = 0; i < categorias.length; i++) {
            System.out.println((i + 1) + " - " + categorias[i].getDescricao());
        }

        while (true) {
            int escolha = lerInteiro(scanner, "Escolha a categoria: ");
            if (escolha >= 1 && escolha <= categorias.length) {
                return categorias[escolha - 1];
            }
            System.out.println("Categoria inválida. Escolha um número da lista.");
        }
    }
}