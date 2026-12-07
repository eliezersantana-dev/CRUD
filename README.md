# CRUD dos Crias — Sistema de Cadastro de Clientes e Contatos

Projeto Integrador do Senac (ADS). Sistema em **Java Console** que usa **matrizes** (`String[][]`) como estrutura de dados.

## 1. Contexto

Uma empresa precisa de um sistema simples para cadastro de clientes e seus contatos. Cada cliente pode ter vários contatos, como telefone, e-mail, WhatsApp, Instagram e site.

Não há variável global na classe: quando uma função precisa de `clientes` e/ou `contatos`, eles são passados por parâmetro.

## 2. Objetivo

Sistema CRUD completo com:

- Cadastro de clientes
- Cadastro de contatos
- Relação 1 para muitos (cliente → contatos)
- Listagem em formato de tabela
- Ordenação manual
- Crescimento dinâmico das matrizes

## 3. Squad

| Membro | Responsabilidades |
|---|---|
| **Makay** | Estrutura base, menus (principal, clientes e contatos), `aumentarMatrizClientes`, `aumentarMatrizContatos`, `copiarLinha`, integração final |
| **Eli** | `incluirCliente`, `listarClientesTabela`, `limparLinha`, `incluirContato`, `listarContatosTabela` |
| **Biel** | `buscarClientePorCodigo`, consulta por código, `alterarCliente`, `buscarContatoPorCodigo`, `listarContatosPorCliente`, plano de testes |
| **Leonnys** | `apagarCliente`, `apagarContato`, `removerContatosDoCliente`, integração da exclusão com os contatos, Trello |
| **Sanches** | `compararNomeCharPorChar`, `trocarLinhas`, `ordenarClientesPorNome`, relatórios, apresentação e testes finais |
| **Rafael** | Git (branches, revisão e merge), README, `alterarContato`, inativar e reativar cliente, extras |

## 4. Estrutura das matrizes

**clientes** (8 colunas)

| Coluna | Campo |
|---|---|
| 0 | Código |
| 1 | Nome |
| 2 | CPF/CNPJ |
| 3 | Data de nascimento |
| 4 | Sexo |
| 5 | Cidade |
| 6 | Estado |
| 7 | Status |

**contatos** (5 colunas)

| Coluna | Campo |
|---|---|
| 0 | Código do contato |
| 1 | Código do cliente |
| 2 | Tipo |
| 3 | Valor |
| 4 | Status |

Linha vazia: `matriz[i][0] == null`.

## 5. Menu principal

```
1 - Gerenciar clientes
2 - Gerenciar contatos
3 - Relatórios
0 - Sair
```

## 6. CRUD de clientes

```
1 - Incluir cliente
2 - Listar clientes (todos os clientes)
3 - Consultar cliente por código
4 - Alterar cliente
5 - Apagar cliente
6 - Ordenar por nome
0 - Voltar
```

- **Incluir:** pede nome, CPF/CNPJ, data de nascimento, sexo, cidade, estado e status. O código é gerado automaticamente (maior código da matriz + 1).
- **Listar:** sempre em formato de tabela (não é aceito formato vertical).
- **Alterar:** lista os clientes, pede o código, mostra o cliente encontrado, confirma (S/N) e pede os novos dados.
- **Apagar:** lista os clientes, mostra o cliente encontrado e confirma a exclusão (S/N). **Ao excluir um cliente, todos os seus contatos são removidos.**

```
Código | Nome           | CPF/CNPJ  | Nascimento | Sexo | Cidade    | Estado | Status
--------------------------------------------------------------------------------------
1      | Maria Souza    | 111111111 | 10/05/1990 | F    | São Paulo | SP     | ATIVO
```

## 7. CRUD de contatos

```
1 - Incluir contato
2 - Listar contatos (todos os clientes)
3 - Listar contatos de um cliente
4 - Alterar contato
5 - Apagar contato
0 - Voltar
```

- **Incluir:** pede primeiro o código do cliente. O contato só é incluído se o cliente existir; o sistema mostra "Cliente encontrado: nome". Status sempre ATIVO.
- **Tipos sugeridos:** Telefone, WhatsApp, Email, Instagram, Site, LinkedIn, Outro.
- **Listar:** tabela com o nome do cliente (JOIN manual).
- **Listar por cliente:** mostra apenas os contatos do cliente escolhido.
- **Alterar:** altera tipo e valor; o status continua ATIVO.
- **Apagar:** confirma (S/N) e recria a matriz sem a linha removida.

```
CodCont | CodCli | Nome Cliente | Tipo     | Valor           | Status
----------------------------------------------------------------------
1       | 1      | Maria Souza  | Email    | maria@email.com | ATIVO
2       | 1      | Maria Souza  | WhatsApp | 11999998888     | ATIVO
```

## 8. Relatórios

- Clientes com o total de contatos de cada um, e no final o total de clientes e o total de contatos
- Sumarização de dados:
  - Total de clientes
  - Total de contatos
  - Média de contatos por cliente
  - Clientes sem contato

## 9. Funções obrigatórias

| Grupo | Função | Responsável |
|---|---|---|
| Clientes | `aumentarMatrizClientes` | Makay |
| Clientes | `incluirCliente` | Eli |
| Clientes | `listarClientesTabela` | Eli |
| Clientes | `buscarClientePorCodigo` | Biel |
| Clientes | `alterarCliente` | Biel |
| Clientes | `apagarCliente` | Leonnys |
| Clientes | `ordenarClientesPorNome` | Sanches |
| Contatos | `aumentarMatrizContatos` | Makay |
| Contatos | `incluirContato` | Eli |
| Contatos | `listarContatosTabela` | Eli |
| Contatos | `listarContatosPorCliente` | Biel |
| Contatos | `alterarContato` | Rafael |
| Contatos | `apagarContato` | Leonnys |
| Auxiliares | `compararNomeCharPorChar` | Sanches |
| Auxiliares | `copiarLinha` | Makay |
| Auxiliares | `limparLinha` | Eli |
| Auxiliares | `trocarLinhas` | Sanches |

Funções de apoio criadas pela squad: `buscarContatoPorCodigo` (Biel) e `removerContatosDoCliente` (Leonnys).

## 10. Desafio extra

| Extra | Responsável |
|---|---|
| Pesquisar cliente por parte do nome | Rafael |
| Listar contatos por tipo | Rafael |
| Ordenar contatos por tipo | Rafael |
| Inativar cliente em vez de apagar | Rafael |
| Menu para reativar cliente | Rafael |
| Validar CPF/CNPJ apenas pelo tamanho | A definir |

## 11. Regras técnicas

**Permitido:** `Scanner`, `String`, `String[][]`, `int`, `if / else`, `switch`, `for`, `while / do while`, funções `static`, `charAt()`, `length()`, `toUpperCase()`.

**Proibido:** `ArrayList`, `List`, `Map`, `HashMap`, banco de dados, arquivos, classes de entidade, objetos Cliente ou Contato, `compareTo()`, `compareToIgnoreCase()`, `Arrays.sort()`, `Collections.sort()`, bibliotecas externas.

## 12. Convenções da squad

- Matrizes: `clientes` e `contatos`
- Scanner: `sc` (sempre por parâmetro)
- Parâmetro de posição: `posicao`
- Contadores do `for`: `i`, `j`, `c`, `x` (nessa ordem)
- A quantidade não é passada: usar `.length` e ignorar as linhas `null`
- `copiarLinha`, `limparLinha` e `trocarLinhas` usam `linha.length`, pois `clientes` tem 8 colunas e `contatos` tem 5
- Funções que mudam o tamanho da matriz (`aumentarMatriz...`, `incluir...`, `apagar...`, `removerContatosDoCliente`) devolvem a matriz nova (`String[][]`); as demais (`alterar...`, `listar...`) são `void`

```java
contatos = incluirContato(contatos, clientes, sc);
int posicao = buscarContatoPorCodigo(contatos, codigo);
contatos = removerContatosDoCliente(contatos, codigoCliente);
```

`apagarCliente` devolve só a matriz de clientes; a limpeza dos contatos é feita no menu, chamando `removerContatosDoCliente` logo depois.

## 13. Ordem de desenvolvimento

1. Makay entrega as matrizes, os menus e `aumentarMatriz...`
2. Biel entrega `buscarClientePorCodigo` e `buscarContatoPorCodigo`
3. Eli, Leonnys, Sanches e Rafael trabalham em paralelo
4. Makay faz a integração final e todos fazem os testes

## 14. Git

Branches, padrão de commits e fluxo de merge: **a definir** pela squad (responsável: Rafael).

## 15. Trello

Quadro mantido pelo Leonnys, seguindo o Backlog sugerido no enunciado (estrutura, matrizes, menus, CRUDs, ordenação, relatórios, README, plano de testes e testes finais).

## 16. Como executar

```bash
javac Main.java
java Main
```
