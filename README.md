# Projetos Java

Projetos práticos de estudo em Java para aplicar lógica de programação, entrada de dados e estruturas de decisão.

## Projetos

| Projeto | Descrição |
| --- | --- |
| [Calculadora](calculadora/Main.java) | Operações aritméticas com validação de divisão por zero. |
| [Conversor de moedas](conversor-moedas/Main.java) | Conversão de reais para dólares ou ienes com cotações fixas ilustrativas. |
| [Caixa eletrônico](caixa-eletronico/Main.java) | Simulação de saque e depósito com validação de saldo e valores. |
| [Simulador de lanchonete](simulador-lanchonete/Main.java) | Atendimento simples com cardápio e seleção de itens. |
| [Boletim do aluno](boletim-aluno/Main.java) | Calcula a média de três notas e informa a situação do aluno conforme média e frequência. |
| [Calculadora de IMC](calculadora-imc/Main.java) | Calcula o índice de massa corporal a partir de peso e altura e exibe uma classificação por faixas. Exemplo educacional, não diagnóstico. |
| [Simulador de juros compostos](simulador-juros-compostos/Main.java) | Simula a evolução mensal de um saldo com taxa fixa de 1% ao mês e exibe o valor acumulado. |

| [Validador de senhas](validador-senhas/Main.java) | Verifica tamanho mínimo, letras maiúsculas e minúsculas e números, indicando requisitos pendentes. |

## Tecnologias e conceitos

- Java
- Métodos da classe Character e laços while
- Scanner e entrada de dados
- Laço `for` e atualização acumulativa de saldo
- Métodos estáticos e tratamento de exceções
- Locale e formatação de números
- Condicionais e switch
- Operações matemáticas e validação de valores

## Como executar

Instale um JDK moderno (Java 17 ou superior). Entre na pasta do projeto desejado e execute:

```bash
javac Main.java
java Main
```

Na calculadora de IMC, use ponto como separador decimal (por exemplo, 1.75), pois a entrada usa Locale.US.

Os projetos são independentes e utilizam a classe `Main`.
