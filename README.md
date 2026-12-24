# Projetos Java

Portfólio de projetos práticos desenvolvidos em Java durante meus estudos de programação. Cada projeto é independente e aplica conceitos como lógica, estruturas de controle, entrada de dados e validação.

## Projetos

| Projeto | Descrição |
| --- | --- |
| [Calculadora](calculadora/Main.java) | Realiza operações aritméticas com validação de divisão por zero. |
| [Conversor de moedas](conversor-moedas/Main.java) | Converte reais para dólares ou ienes usando cotações fixas ilustrativas. |
| [Caixa eletrônico](caixa-eletronico/Main.java) | Simula saques e depósitos com validação de saldo e valores. |
| [Simulador de lanchonete](simulador-lanchonete/Main.java) | Simula um atendimento com cardápio e seleção de itens. |
| [Boletim do aluno](boletim-aluno/Main.java) | Calcula a média de três notas e determina a situação do aluno conforme média e frequência. |
| [Calculadora de IMC](calculadora-imc/Main.java) | Calcula o IMC a partir de peso e altura e apresenta uma classificação por faixas. Exemplo educacional, não diagnóstico. |
| [Simulador de juros compostos](simulador-juros-compostos/Main.java) | Simula a evolução mensal de um saldo com taxa fixa de 1% ao mês. |
| [Validador de senhas](validador-senhas/Main.java) | Verifica tamanho mínimo, letras maiúsculas e minúsculas e números, indicando requisitos pendentes. |

## Conceitos praticados

- Entrada de dados com `Scanner`
- Condicionais e `switch`
- Laços de repetição `for` e `while`
- Métodos estáticos e tratamento de exceções
- Operações matemáticas e validação de valores
- Formatação de números com `Locale`
- Verificação de caracteres com a classe `Character`

## Estrutura do repositório

Cada pasta contém um projeto independente, com seu próprio arquivo `Main.java`.

## Como executar

**Pré-requisito:** JDK 17 ou superior.

1. Abra o terminal na pasta do projeto desejado.
2. Compile e execute:

```bash
javac Main.java
java Main
```

Na calculadora de IMC, use ponto como separador decimal (por exemplo, `1.75`), pois a entrada usa `Locale.US`.

## Objetivo

Consolidar os fundamentos de Java por meio de exercícios práticos e registrar minha evolução como desenvolvedor.
