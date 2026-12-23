# FinanceControl

Aplicação de linha de comando (CLI) para controle financeiro pessoal, desenvolvida em **Java puro (JDK 24)**. O objetivo do projeto foi consolidar na prática os fundamentos de Programação Orientada a Objetos (POO), arquitetura em camadas e tratamento defensivo de erros, com base nos estudos da *Maratona Java* (DevDojo).

---

## Funcionalidades

- **Cadastro de cartões** de três tipos diferentes:
    - **Débito:** controle direto por saldo.
    - **Crédito:** controle de limite total e dia de fechamento da fatura.
    - **Vale Alimentação:** saldo dedicado com restrição de categorias permitidas.
- **Registro de receitas e gastos** vinculados a um cartão específico.
- **Listagem de cartões** com exibição de tipo e saldo/limite atual.
- **Extrato completo** de transações formatado no padrão brasileiro (`dd/MM/yyyy` e valores com duas casas decimais).
- **Filtro de transações por mês e ano.**
- **Validação de entradas no console** para evitar quebra do programa por dados inválidos ou datas inexistentes.

---

## Estrutura do Projeto

O código foi organizado separando responsabilidades em pacotes:

```text
src/
├── domain/
│   ├── Cartao.java               # Classe abstrata base
│   ├── CartaoCredito.java        # Regras de limite e fechamento
│   ├── CartaoDebito.java         # Regras de saldo
│   ├── ValeAlimentacao.java      # Regras de saldo e categoria
│   ├── Transacao.java            # Registro de lançamentos
│   └── enums/
│       ├── CategoriaDespesa.java # Categorias de gastos
│       └── TipoTransacao.java    # Receita ou Despesa
├── exception/
│   ├── CategoriaNaoPermitidaException.java
│   ├── LimiteExcedidoException.java
│   ├── SaldoInsuficienteException.java
│   └── ValorInvalidoException.java
├── service/
│   └── FinancasService.java      # Regras de negócio e gestão em memória
├── util/
│   ├── DataUtil.java             # Conversão e formatação com java.time
│   └── ValidadorUtil.java        # Validação de texto, valor e data com Regex
└── main/
    └── Main.java                 # Interface de menu no terminal