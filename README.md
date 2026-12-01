# Interpreter - Cálculos Escolares

## Sobre o projeto

Este projeto apresenta uma aplicação do padrão comportamental **Interpreter**, utilizando como domínio o contexto escolar.

A implementação foi desenvolvida a partir do exemplo disponibilizado pelo professor no repositório [padroes-projeto](https://github.com/marcoaparaujo/padroes-projeto), mantendo a estrutura original e ampliando suas funcionalidades.

O objetivo foi demonstrar como o interpretador pode ser reutilizado para executar diferentes fórmulas matemáticas relacionadas ao desempenho dos alunos.

## Alterações realizadas

Foram preservadas as classes responsáveis pela interpretação das expressões aritméticas:

- `InterpretadorExpressao`
- `InterpretadorExpressoesAritmeticas`
- `Numero`
- `Adicao`
- `Subtracao`
- `Multiplicacao`
- `Divisao`

As classes `Aluno` e `Escola` foram ampliadas para contemplar novos cálculos, mantendo a funcionalidade original de cálculo de nota.

### Novos cálculos implementados

| Funcionalidade | Descrição |
|---|---|
| Cálculo da nota | Mantém o cálculo original, utilizando duas notas |
| Média ponderada | Calcula a média considerando pesos diferentes para cada nota |
| Percentual de aproveitamento | Converte a nota final para uma escala percentual |
| Média com recuperação | Calcula a média entre a nota original e a nota de recuperação |

## Testes

Os testes originais foram mantidos e novos casos foram acrescentados.

### AlunoTest

- Cálculo original da nota.
- Cálculo da média ponderada.
- Cálculo do percentual de aproveitamento.
- Cálculo da média com recuperação.

### InterpretadorExpressaoTest

Os testes originais verificam as operações de soma, subtração, multiplicação e divisão, além de expressões combinadas e situações de expressão inválida.

Também foi acrescentado um teste para a interpretação de uma expressão de média ponderada.