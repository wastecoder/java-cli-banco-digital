# Banco Digital com POO em Java

Este projeto tem como objetivo modelar um **Banco Digital** utilizando conceitos de **Programação Orientada a Objetos (POO)** em Java,
simulando funcionalidades bancárias básicas como contas, clientes, transações e gerenciamento de saldo.

O sistema representa as principais funcionalidades de um banco, divididas em três componentes principais:

1. **Gestão de Contas**: Permite criar, remover e listar contas, além de consultar detalhes e histórico de transações.
2. **Gestão de Clientes**: Permite adicionar e listar clientes, além de buscar informações por CPF.
3. **Operações Bancárias**: Permite realizar saques, depósitos, transferências e imprimir extratos das contas.

A abordagem do projeto utiliza **orientação a objetos**, com abstrações claras para **Banco**, **Conta**, **Cliente**, **Gerente** e **Transacao**.
Isso garante **modularidade, reutilização e facilidade de manutenção**, permitindo expandir ou alterar funcionalidades sem impactar outras partes do sistema.

O projeto inclui:

- Interfaces `IBancoService` e `IContaService` definindo operações essenciais.
- Implementações concretas `BancoService` e `ContaService` para cada interface.
- Classes `Banco`, `Conta` (subclasses: `ContaCorrente` e `ContaPoupanca`), `Pessoa` (subclasses: `Cliente`, `Gerente`), `Transacao` e `Endereco`.
- Enumeração `TransacaoTipo` para diferenciar tipos de transações.
- Estrutura de relacionamento entre clientes, contas e transações, demonstrando composição e herança.

---

## Descrição do desafio

O projeto segue o desafio de **POO da DIO**, onde o objetivo é:

- Criar o diagrama UML do banco digital, representando contas, clientes, gerente e transações.
- Implementar as classes e interfaces em Java, demonstrando o uso de herança, composição e abstração.
- Garantir que o banco funcione de maneira modular, permitindo futuras expansões como novos tipos de conta ou serviços bancários.

Link do desafio: [Lab Banco Digital OO](https://github.com/falvojr/lab-banco-digital-oo)



---


## Diagrama de classes: service

```mermaid
classDiagram
    class IBancoService {
        <<interface>>
        +adicionarConta(Banco banco, Conta conta)
        +removerConta(Banco banco, Conta conta)
        +listarContas(Banco banco) List~Conta~
        +adicionarCliente(Banco banco, Cliente cliente)
        +listarClientes(Banco banco) List~Cliente~
        +buscarContaPorNumero(Banco banco, int numero) Conta
        +buscarClientePorCpf(Banco banco, String cpf) Cliente
    }

    class IContaService {
        <<interface>>
        +sacar(Conta conta, double valor)
        +depositar(Conta conta, double valor)
        +transferir(Conta origem, Conta destino, double valor)
        +imprimirExtrato(Conta conta)
        +detalhesConta(Conta conta)
    }

    class BancoService
    class ContaService

    IBancoService <|.. BancoService
    IContaService <|.. ContaService
```


---


## Diagrama de classes: pessoa

```mermaid
classDiagram
    class Pessoa {
        #nome: String
        #cpf: String
        #dataNascimento: LocalDate
        #endereco: Endereco
    }

    class Cliente

    class Gerente {
        -matricula: String
    }

    class Endereco {
        -logradouro: String
        -numero: String
        -estado: String
        -cidade: String
        -cep: String
    }

    Pessoa <|-- Cliente
    Pessoa <|-- Gerente
    Pessoa "1" o-- "1" Endereco : endereco
```


---


## Diagrama de classes: banco

```mermaid
classDiagram
    class Banco {
        -nome: String
        -cnpj: String
        -telefone: String
        -endereco: Endereco
        -gerente: Gerente
        -contas: List~Conta~
        -clientes: List~Cliente~
    }

    class Conta {
        #agencia: int
        #numero: int
        #saldo: double
        #ativa: boolean
        #dataAbertura: LocalDate
        #cliente: Cliente
        #historico: List~Transacao~
    }

    class ContaCorrente {
        -taxaMensal: double
    }

    class ContaPoupanca {
        -taxaRendimento: double
    }

    class Transacao {
        -dataHora: LocalDateTime
        -tipo: TransacaoTipo
        -valor: double
        -origem: Conta
        -destino: Conta
    }

    Conta <|-- ContaCorrente
    Conta <|-- ContaPoupanca

    Banco "1" o-- "*" Conta : contas
    Banco "1" o-- "*" Cliente : clientes
    Banco "1" o-- "1" Gerente : gerente
    Banco "1" o-- "1" Endereco : endereco

    Conta "1" o-- "*" Transacao : historico
    Transacao "1" --> "1" Conta : origem
    Transacao "1" --> "1" Conta : destino
```

