# Cálculo de Média

Atividade de Java: um programa de terminal que lê quatro notas, calcula a média aritmética e mostra o resultado no console.

**Autora:** Clarisse Montenegro

## O que o programa faz

1. Pede as quatro notas, uma de cada vez.
2. Confere cada valor digitado. Se ele não for um número entre 0 e 10, explica o motivo e pede a mesma nota de novo.
3. Soma as quatro notas e divide por quatro.
4. Mostra a média com duas casas decimais, no formato brasileiro (`7,50`).

## Ambiente

| Item | Versão validada |
|---|---|
| Java (JDK) | 21.0.13 |

O programa usa só a biblioteca padrão do Java. Não há dependências para instalar. Qualquer JDK a partir da versão 19 compila o código.

## Instalação

```powershell
git clone https://github.com/MontenegroEngComp/Tarefa-Calculo-Media.git
cd Tarefa-Calculo-Media
```

## Execução

Na raiz do projeto, compile e execute:

```powershell
javac -d out src/CalculoMedia.java
java -cp out CalculoMedia
```

O primeiro comando gera o arquivo compilado na pasta `out/`, que fica fora do Git. O segundo inicia o programa.

As notas aceitam vírgula ou ponto como separador decimal: `8,5` e `8.5` são a mesma nota.

## Exemplo de entrada e saída

Entrada válida:

```text
Digite a 1ª nota (0 a 10): 7
Digite a 2ª nota (0 a 10): 8,5
Digite a 3ª nota (0 a 10): 6
Digite a 4ª nota (0 a 10): 9.5
Média aritmética: 7,75
```

Entrada com valores recusados:

```text
Digite a 1ª nota (0 a 10): abc
Valor inválido. Digite um número, como 7 ou 8,5.
Digite a 1ª nota (0 a 10): 11
A nota deve estar entre 0 e 10.
Digite a 1ª nota (0 a 10): 7
Digite a 2ª nota (0 a 10): 8
Digite a 3ª nota (0 a 10): 6
Digite a 4ª nota (0 a 10): 9
Média aritmética: 7,50
```

## Erros tratados

Em todos os casos o programa mostra uma mensagem compreensível, sem exibir a exceção do Java.

| Situação | Mensagem | O que acontece |
|---|---|---|
| Texto no lugar do número ou entrada vazia | `Valor inválido. Digite um número, como 7 ou 8,5.` | A mesma nota é pedida de novo |
| Número abaixo de 0 ou acima de 10 | `A nota deve estar entre 0 e 10.` | A mesma nota é pedida de novo |
| Entrada encerrada antes da quarta nota (`Ctrl + Z` no Windows, `Ctrl + D` no Linux ou macOS) | `A entrada foi encerrada antes das quatro notas. Nenhuma média foi calculada.` | O programa termina sem calcular |

## Testes

O programa pode ser testado sem digitar, enviando as notas pela entrada padrão.

No PowerShell:

```powershell
'7', '8,5', '6', '9.5' | java -cp out CalculoMedia
```

No Linux, no macOS ou no Git Bash:

```bash
printf '7\n8,5\n6\n9.5\n' | java -cp out CalculoMedia
```

Cenários verificados:

| Entrada | Resultado esperado |
|---|---|
| `7`, `8,5`, `6`, `9.5` | `Média aritmética: 7,75` |
| `10`, `10`, `10`, `10` | `Média aritmética: 10,00` |
| `0`, `0`, `0`, `0,1` | `Média aritmética: 0,03` |
| `abc`, vazio, `11`, `-1`, depois `7`, `8`, `6`, `9` | Quatro recusas e `Média aritmética: 7,50` |
| Só `7` e `8` | Mensagem de entrada encerrada, sem média |

## Organização do código

Todo o código está em [src/CalculoMedia.java](src/CalculoMedia.java).

| Responsabilidade | Onde fica |
|---|---|
| Fluxo principal e exibição da média | `main` |
| Leitura e validação de cada nota | `lerNota` |
| Cálculo da média aritmética | `calcularMedia` |
| Quantidade de notas e limites aceitos | Constantes `QUANTIDADE_DE_NOTAS`, `NOTA_MINIMA` e `NOTA_MAXIMA` |

## Limites do projeto

- Calcula sempre a média de quatro notas, todas com o mesmo peso.
- A escala aceita é de 0 a 10.
- A média é arredondada para duas casas decimais apenas na exibição.
- É um programa de terminal. Não há interface gráfica nem gravação dos resultados.
