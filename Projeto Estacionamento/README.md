# Sistema de Estacionamento Serra

Projeto em Java para controle de um estacionamento com até dez vagas.

## Estrutura

- `Estacionamento_Serra`: controla vagas, entradas, saídas, consultas e relatório.
- `Sistema_Serra`: fornece o menu e realiza a leitura dos dados pelo terminal.
- `Veiculo`: classe base com placa, modelo e hora de entrada.
- `Carro`, `Moto` e `Caminhonete`: subclasses que definem o tipo e calculam o preço.

## Funcionamento do `Estacionamento_Serra`

A classe possui um array de dez posições:

```java
private Veiculo[] vagas = new Veiculo[10];
```

Uma posição com `null` representa uma vaga vazia. Cada veículo ocupado ocupa uma posição dessa array.

### Tipos de veículo

| Tipo informado | Classe criada |
|---|---|
| `1` | `Carro` |
| `2` | `Moto` |
| `3` | `Caminhonete` |

### Registrar entrada

`registrarEntrada(tipo, placa, modelo, hora)` tenta cadastrar um veículo no pátio.

Antes do cadastro, o método valida:

- a placa não pode estar vazia;
- o tipo precisa ser `1`, `2` ou `3`;
- a placa não pode estar repetida;
- deve existir uma vaga livre;
- a hora precisa estar entre `0` e `23`.

O veículo é criado como uma subclasse de `Veiculo` e armazenado na primeira posição vazia da array. A vaga exibida ao usuário corresponde à posição mais um, por exemplo: índice `0` representa a vaga `1`.

### Buscar veículo

`buscar(placa)` percorre todas as vagas e retorna o índice do veículo encontrado.

- Retorna um número de `0` a `9` quando a placa está no pátio.
- Retorna `-1` quando a placa não foi encontrada.

### Consultar veículo

`consultar(placa)` procura o veículo pela placa e mostra sua vaga, tipo, placa, modelo e hora de entrada.

Quando a placa não existe, a mensagem `Veículo não encontrado.` é exibida.

### Listar veículos

`listar()` mostra todos os veículos que estão no pátio, indicando o número da vaga.

Quando nenhuma vaga está ocupada, mostra `Nenhum veículo no pátio.`

`listarPorHoraEntrada()` cria uma ordem contendo apenas as vagas ocupadas e organiza os veículos pela hora de entrada usando o algoritmo Bubble Sort.

### Registrar saída

`registrarSaida(placa, horaSaida)` realiza o processo de retirada de um veículo.

As validações são:

- o veículo deve existir no pátio;
- a hora deve estar entre `0` e `23`;
- a hora de saída não pode ser anterior à hora de entrada.

Em seguida, o sistema calcula a quantidade de horas:

```text
horas = horaSaida - horaEntrada
```

Quando o veículo entra e sai na mesma hora, o sistema cobra uma hora.

O valor é calculado pelo método `calcularValor(horas)` da subclasse correspondente:

| Tipo | Primeira hora | Hora adicional |
|---|---:|---:|
| Carro | R$ 10,00 | R$ 5,00 |
| Moto | R$ 6,00 | R$ 3,00 |
| Caminhonete | R$ 15,00 | R$ 7,00 |

Exemplo para um carro que ficou três horas:

```text
R$ 10,00 + R$ 5,00 + R$ 5,00 = R$ 20,00
```

Após o cálculo:

- o valor é somado ao total arrecadado;
- o contador de saídas do tipo é incrementado;
- a vaga recebe `null` e fica disponível novamente.

O cálculo usa polimorfismo: `Estacionamento_Serra` chama `calcularValor(horas)` sem precisar verificar qual classe específica executará o método.

### Contagem por tipo

`contarSaida(Veiculo veiculo)` usa `instanceof` para identificar a subclasse que saiu:

- `Carro`;
- `Moto`;
- `Caminhonete`.

Essa contagem é usada pelo relatório do dia.

### Relatório

`relatorio()` mostra:

- total arrecadado;
- quantidade de saídas de carros;
- quantidade de saídas de motos;
- quantidade de saídas de caminhonetes;
- quantidade de veículos no pátio;
- quantidade de vagas livres.

## Sistema interativo

`Sistema_Serra` cria uma instância de `Estacionamento_Serra` e apresenta um menu em loop.

| Opção | Ação |
|---|---|
| `1` | Registrar entrada |
| `2` | Listar veículos no pátio |
| `3` | Buscar veículo pela placa |
| `4` | Registrar saída |
| `5` | Exibir relatório do dia |
| `6` | Listar veículos pela hora de entrada |
| `0` | Encerrar o programa |

As placas digitadas pelo usuário são convertidas para letras maiúsculas antes da consulta ou cadastro.

## Limitação atual

As horas são representadas por inteiros entre `0` e `23`. O projeto não implementa passagem para o dia seguinte nem datas completas. Por isso, uma saída só é válida quando sua hora for igual ou posterior à hora de entrada.
