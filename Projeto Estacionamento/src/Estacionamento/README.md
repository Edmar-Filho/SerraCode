/*
Edmar Filho
Maria Silva
Iara Moreira
*/

# Sistema de Estacionamento Serra

Este pacote controla as vagas e os registros de entrada e saída do estacionamento.

## Estrutura do pacote

- `Estacionamento_Serra`: gerencia vagas, veículos, totais e relatórios.
- `Sistema_Serra`: executa o menu interativo no terminal.
- `Veiculo`: representa os dados comuns de um veículo.
- `Carro`, `Moto` e `Caminhonete`: representam os tipos de veículo e suas tarifas.

## Funcionamento de `Estacionamento_Serra`

A classe possui dez vagas representadas por um array:

```java
private Veiculo[] vagas = new Veiculo[10];
```

Uma posição `null` representa uma vaga livre. Uma posição preenchida contém um objeto de uma das classes de veículo.

### Tipos de veículo

| Tipo | Classe |
|---|---|
| `1` | `Carro` |
| `2` | `Moto` |
| `3` | `Caminhonete` |

### Entrada

`registrarEntrada(tipo, placa, modelo, hora)` valida:

- placa não vazia;
- tipo válido;
- placa ainda não cadastrada;
- disponibilidade de vaga;
- hora entre `0` e `23`.

O método cria o objeto correspondente e o coloca na primeira vaga vazia.

### Busca e consulta

`buscar(placa)` percorre o array e retorna o índice do veículo ou `-1` quando não encontra o veículo.

`consultar(placa)` usa o resultado da busca e mostra o número da vaga e os dados do veículo.

### Listagem

`listar()` exibe apenas as vagas ocupadas.

`listarPorHoraEntrada()` ordena os veículos pela hora de entrada usando Bubble Sort e exibe a ordem organizada.

### Saída e cobrança

`registrarSaida(placa, horaSaida)` valida o veículo e as horas, calcula a duração e chama `calcularValor(horas)` no objeto correspondente.

Quando a entrada e a saída ocorrerem na mesma hora, o sistema cobra uma hora.

| Tipo | Primeira hora | Hora adicional |
|---|---:|---:|
| Carro | R$ 10,00 | R$ 5,00 |
| Moto | R$ 6,00 | R$ 3,00 |
| Caminhonete | R$ 15,00 | R$ 7,00 |

Após o pagamento, o método:

- soma o valor ao total arrecadado;
- incrementa o contador do tipo que saiu;
- libera a vaga com `null`.

### Relatório

`relatorio()` mostra o total arrecadado, saídas por tipo, veículos no pátio e vagas livres.

## Menu

O método `main` de `Sistema_Serra` oferece as opções:

- `1`: registrar entrada;
- `2`: listar veículos;
- `3`: consultar placa;
- `4`: registrar saída;
- `5`: exibir relatório;
- `6`: ordenar e listar pela hora de entrada;
- `0`: sair.
