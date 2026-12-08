# CRUD — Sistema de Cadastro de Clientes e Contatos

Projeto Integrador do Senac (ADS). Sistema em **Java Console** que usa **matrizes** (`String[][]`) como estrutura de dados.

**Repositório:** https://github.com/eliezersantana-dev/CRUD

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
| **Makay** | Estrutura base, menus (principal, clientes, contatos e relatórios), `aumentarMatrizClientes`, `aumentarMatrizContatos`, `copiarLinha`, Git (branches, revisão e merge) e integração final |
| **Eli** | `incluirCliente`, `listarClientesTabela`, `limparLinha`, `incluirContato`, `listarContatosTabela`, README |
| **Biel** | `buscarClientePorCodigo`, consulta por código, `alterarCliente`, `buscarContatoPorCodigo`, `listarContatosPorCliente`, `alterarContato`, plano de testes |
| **Leonnys** | `apagarCliente`, `apagarContato`, `removerContatosDoCliente`, integração da exclusão com os contatos, inativar e reativar cliente, Trello |
| **Sanches** | `compararNomeCharPorChar`, `trocarLinhas`, `ordenarClientesPorNome`, relatórios, extras (pesquisa por nome, contatos por tipo), apresentação e testes finais |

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

## 5. Menus

**Menu principal**

```
1 - Clientes
2 - Contatos
3 - Relatórios
0 - Sair
```

**Menu de clientes**

```
1 - Incluir cliente
2 - Listar clientes
3 - Consultar cliente por código
4 - Alterar cliente
5 - Apagar cliente e seus contatos
6 - Ordenar clientes por nome
7 - Inativar / Reativar cliente
0 - Voltar
```

**Menu de contatos**

```
1 - Incluir contato
2 - Listar contatos
3 - Listar contatos de um cliente
4 - Alterar contato
5 - Apagar contato
0 - Voltar
```

**Menu de relatórios**

```
1 - Clientes com total de contatos
2 - Sumarização
3 - Pesquisar cliente por parte do nome
4 - Listar contatos por tipo
5 - Ordenar contatos por tipo
0 - Voltar
```

## 6. Clientes

- **Incluir:** pede nome, CPF/CNPJ, data de nascimento, sexo, cidade, estado e status (ATIVO ou INATIVO). O código é gerado automaticamente (maior código da matriz + 1).
- **Listar:** sempre em formato de tabela, com o total de clientes no final.
- **Consultar:** localiza o cliente pelo código e mostra seus dados.
- **Alterar:** localiza o cliente pelo código e altera os dados.
- **Apagar:** pede confirmação (S/N) e recria a matriz sem a linha. **Ao excluir um cliente, todos os seus contatos são removidos.**
- **Ordenar por nome:** ordenação manual (bubble sort) com comparação caractere por caractere.
- **Inativar / Reativar:** alterna o status do cliente entre ATIVO e INATIVO, em vez de apagar.

```
COD    NOME                 CPF                NASCIMENTO    SEXO       CIDADE             UF       STATUS
1      Maria Souza          111111111          10/05/1990    F          São Paulo          SP       ATIVO
```

## 7. Contatos

- **Incluir:** pede primeiro o código do cliente. O contato só é incluído se o cliente existir; o sistema mostra "Cliente encontrado: nome". Status sempre ATIVO.
- **Tipos sugeridos:** Telefone, WhatsApp, Email, Instagram, Site, LinkedIn, Outro.
- **Listar:** tabela com o nome do cliente (JOIN manual).
- **Listar por cliente:** mostra apenas os contatos do cliente escolhido.
- **Alterar:** altera tipo e valor; o status continua ATIVO.
- **Apagar:** pede confirmação (S/N) e recria a matriz sem a linha removida.

```
CodCont | CodCli | Nome Cliente         | Tipo         | Valor                     | Status
1       | 1      | Maria Souza          | Email        | maria@email.com           | ATIVO
2       | 1      | Maria Souza          | WhatsApp     | 11999998888               | ATIVO
```

## 8. Relatórios e extras

- **Clientes com total de contatos:** lista cada cliente com a quantidade de contatos e, no final, o total de clientes e o total de contatos.
- **Sumarização:** total de clientes, total de contatos, média de contatos por cliente e clientes sem contato.
- **Pesquisar cliente por parte do nome.**
- **Listar contatos por tipo.**
- **Ordenar contatos por tipo.**

## 9. Funções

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
| Contatos | `alterarContato` | Biel |
| Contatos | `apagarContato` | Leonnys |
| Auxiliares | `compararNomeCharPorChar` | Sanches |
| Auxiliares | `copiarLinha` | Makay |
| Auxiliares | `limparLinha` | Eli |
| Auxiliares | `trocarLinhas` | Sanches |

**Funções de apoio criadas pela squad:** `buscarContatoPorCodigo` (Biel), `removerContatosDoCliente` e `alternarStatusCliente` (Leonnys), `contarContatosDoCliente` e as funções dos relatórios (Sanches), e `lerInteiro` e `lerNaoVazio` para leitura segura do teclado.

## 10. Desafio extra

| Extra | Situação |
|---|---|
| Pesquisar cliente por parte do nome | Feito |
| Listar contatos por tipo | Feito |
| Ordenar contatos por tipo | Feito |
| Inativar cliente em vez de apagar | Feito |
| Menu para reativar cliente | Feito |

## 11. Regras técnicas

**Permitido:** `Scanner`, `String`, `String[][]`, `int`, `if / else`, `switch`, `for`, `while / do while`, funções `static`, `charAt()`, `length()`, `toUpperCase()`.

**Proibido:** `ArrayList`, `List`, `Map`, `HashMap`, banco de dados, arquivos, classes de entidade, objetos Cliente ou Contato, `compareTo()`, `compareToIgnoreCase()`, `Arrays.sort()`, `Collections.sort()`, bibliotecas externas.

## 12. Convenções da squad

- Matrizes: `clientes` e `contatos`
- Scanner: `sc` (sempre por parâmetro)
- Parâmetro de posição: `posicao`
- Contadores do `for`: `i`, `j`, `c`, `x` (nessa ordem)
- A quantidade não é passada: usar `.length` e ignorar as linhas `null`
- Constantes `static final` para os índices das colunas (`CLI_*` para clientes e `CON_*` para contatos)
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
3. Eli, Leonnys e Sanches trabalham em paralelo
4. Makay faz a integração final e todos fazem os testes

## 14. Git e Trello

- **Git e GitHub:** o código foi versionado no repositório https://github.com/eliezersantana-dev/CRUD, com as alterações de cada membro integradas por Makay.
- **Trello:** as tarefas foram organizadas em quadro mantido por Leonnys, seguindo o Backlog sugerido no enunciado.

## 15. Como executar

```bash
javac Main.java
java Main
```

## 16. Status

Projeto concluído e entregue.
