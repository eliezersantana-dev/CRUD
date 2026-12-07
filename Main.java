import java.util.Scanner;

public class Main {

    static final int CLI_CODIGO = 0;
    static final int CLI_NOME = 1;
    static final int CLI_CPF = 2;
    static final int CLI_DATA_NASCIMENTO = 3;
    static final int CLI_SEXO = 4;
    static final int CLI_CIDADE = 5;
    static final int CLI_ESTADO = 6;
    static final int CLI_STATUS = 7;

    static final int CON_CODIGO = 0;
    static final int CON_CODIGO_CLIENTE = 1;
    static final int CON_TIPO = 2;
    static final int CON_VALOR = 3;
    static final int CON_STATUS = 4;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[][] clientes = new String[0][8];
        String[][] contatos = new String[0][5];
        menuPrincipal(clientes, contatos, sc);
    }

    public static void menuPrincipal(String[][] clientes, String[][] contatos, Scanner sc) {
        int opcao;
        do {
            System.out.println("\n===== CRUD DOS CRIAS =====");
            System.out.println("1 - Clientes");
            System.out.println("2 - Contatos");
            System.out.println("3 - Relatorios");
            System.out.println("0 - Sair");
            opcao = lerInteiro(sc, "Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    clientes = menuClientes(clientes, contatos, sc);
                    break;
                case 2:
                    contatos = menuContatos(clientes, contatos, sc);
                    break;
                case 3:
                    menuRelatorios(clientes, contatos, sc);
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }
        } while (opcao != 0);
    }

    public static int lerInteiro(Scanner sc, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = sc.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero valido.");
            }
        }
    }

    public static String lerNaoVazio(Scanner sc, String mensagem) {
        String valor;
        do {
            System.out.print(mensagem);
            valor = sc.nextLine().trim();
            if (valor.isEmpty()) {
                System.out.println("Campo obrigatorio!");
            }
        } while (valor.isEmpty());
        return valor;
    }

    public static int buscarClientePorCodigo(String[][] clientes, String codigo) {
        if (codigo == null) return -1;
        for (int i = 0; i < clientes.length; i++) {
            if (clientes[i][CLI_CODIGO] != null && clientes[i][CLI_CODIGO].equals(codigo.trim())) {
                return i;
            }
        }
        return -1;
    }

    public static int buscarContatoPorCodigo(String[][] contatos, String codigo) {
        if (codigo == null) return -1;
        for (int i = 0; i < contatos.length; i++) {
            if (contatos[i][CON_CODIGO] != null && contatos[i][CON_CODIGO].equals(codigo.trim())) {
                return i;
            }
        }
        return -1;
    }

    public static String[][] menuClientes(String[][] clientes, String[][] contatos, Scanner sc) {
        int opcao;
        do {
            System.out.println("\\n===== MENU DE CLIENTES =====");
            System.out.println("1 - Incluir cliente");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Consultar cliente por codigo");
            System.out.println("4 - Alterar cliente");
            System.out.println("5 - Apagar cliente e seus contatos");
            System.out.println("6 - Ordenar clientes por nome");
            System.out.println("7 - Inativar / Reativar cliente");
            System.out.println("0 - Voltar");
            opcao = lerInteiro(sc, "Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    clientes = incluirCliente(clientes, sc);
                    break;
                case 2:
                    listarClientesTabela(clientes);
                    break;
                case 3:
                    consultarClientePorCodigo(clientes, sc);
                    break;
                case 4:
                    alterarCliente(clientes, sc);
                    break;
                case 5:
                    System.out.print("Codigo do cliente a apagar: ");
                    String codigo = sc.nextLine().trim();
                    int tamanhoAntes = clientes.length;
                    clientes = apagarCliente(clientes, codigo, sc);
                    if (clientes.length < tamanhoAntes) {
                        contatos = removerContatosDoCliente(contatos, codigo);
                    }
                    break;
                case 6:
                    ordenarClientesPorNome(clientes);
                    listarClientesTabela(clientes);
                    break;
                case 7:
                    System.out.print("Codigo do cliente: ");
                    alternarStatusCliente(clientes, sc.nextLine().trim());
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }
        } while (opcao != 0);
        return clientes;
    }

    public static String[][] aumentarMatrizClientes(String[][] clientes) {
        String[][] novaMatriz = new String[clientes.length + 1][8];
        for (int i = 0; i < clientes.length; i++) novaMatriz[i] = clientes[i];
        return novaMatriz;
    }

    public static String[][] incluirCliente(String[][] clientes, Scanner sc) {
        System.out.println("\n=== INCLUIR CLIENTE ===");
        int maior = 0;
        for (int i = 0; i < clientes.length; i++) {
            if (clientes[i][CLI_CODIGO] != null) {
                int atual = Integer.parseInt(clientes[i][CLI_CODIGO]);
                if (atual > maior) maior = atual;
            }
        }
        String codigo = String.valueOf(maior + 1);
        String[][] novaMatriz = aumentarMatrizClientes(clientes);
        int linha = novaMatriz.length - 1;
        novaMatriz[linha][CLI_CODIGO] = codigo;
        novaMatriz[linha][CLI_NOME] = lerNaoVazio(sc, "Nome: ");
        novaMatriz[linha][CLI_CPF] = lerNaoVazio(sc, "CPF: ");
        novaMatriz[linha][CLI_DATA_NASCIMENTO] = lerNaoVazio(sc, "Data de nascimento: ");
        novaMatriz[linha][CLI_SEXO] = lerNaoVazio(sc, "Sexo: ");
        novaMatriz[linha][CLI_CIDADE] = lerNaoVazio(sc, "Cidade: ");
        novaMatriz[linha][CLI_ESTADO] = lerNaoVazio(sc, "Estado: ");
        String status = lerNaoVazio(sc, "Status (ATIVO/INATIVO): ").toUpperCase();
        while (!status.equals("ATIVO") && !status.equals("INATIVO")) {
            System.out.println("Status invalido. Digite ATIVO ou INATIVO.");
            status = lerNaoVazio(sc, "Status (ATIVO/INATIVO): ").toUpperCase();
        }
        novaMatriz[linha][CLI_STATUS] = status;
        System.out.println("Cliente " + codigo + " cadastrado com sucesso!");
        return novaMatriz;
    }

    public static void listarClientesTabela(String[][] clientes) {
        System.out.println("\n=== LISTA DE CLIENTES ===");
        System.out.printf("%-6s %-20s %-18s %-13s %-10s %-18s %-8s %-10s%n", "COD", "NOME", "CPF", "NASCIMENTO", "SEXO", "CIDADE", "UF", "STATUS");
        int total = 0;
        for (int i = 0; i < clientes.length; i++) {
            if (clientes[i][CLI_CODIGO] != null) {
                System.out.printf("%-6s %-20s %-18s %-13s %-10s %-18s %-8s %-10s%n",
                        clientes[i][0], clientes[i][1], clientes[i][2], clientes[i][3], clientes[i][4], clientes[i][5], clientes[i][6], clientes[i][7]);
                total++;
            }
        }
        if (total == 0) System.out.println("Nenhum cliente cadastrado.");
        else System.out.println("Total de clientes: " + total);
    }

    public static void consultarClientePorCodigo(String[][] clientes, Scanner sc) {
        System.out.println("\\n=== CONSULTAR CLIENTE POR CODIGO ===");
        String codigo = lerNaoVazio(sc, "Codigo do cliente: ");
        int posicao = buscarClientePorCodigo(clientes, codigo);

        if (posicao == -1) {
            System.out.println("Cliente inexistente!");
            return;
        }

        System.out.printf("%-6s | %-20s | %-18s | %-13s | %-10s | %-18s | %-8s | %-10s%n",
                "Codigo", "Nome", "CPF/CNPJ", "Nascimento", "Sexo", "Cidade", "Estado", "Status");
        System.out.println("---------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-6s | %-20s | %-18s | %-13s | %-10s | %-18s | %-8s | %-10s%n",
                clientes[posicao][CLI_CODIGO], clientes[posicao][CLI_NOME],
                clientes[posicao][CLI_CPF], clientes[posicao][CLI_DATA_NASCIMENTO],
                clientes[posicao][CLI_SEXO], clientes[posicao][CLI_CIDADE],
                clientes[posicao][CLI_ESTADO], clientes[posicao][CLI_STATUS]);
    }

    public static void alterarCliente(String[][] clientes, Scanner sc) {
        System.out.print("Codigo do cliente: ");
        String codigo = sc.nextLine().trim();
        int posicao = buscarClientePorCodigo(clientes, codigo);
        if (posicao == -1) {
            System.out.println("Cliente inexistente!");
            return;
        }
        System.out.println("Deixe os campos vazios para manter os dados atuais.");
        String valor;
        System.out.print("Nome (" + clientes[posicao][1] + "): ");
        valor = sc.nextLine().trim();
        if (!valor.isEmpty()) clientes[posicao][1] = valor;
        System.out.print("CPF (" + clientes[posicao][2] + "): ");
        valor = sc.nextLine().trim();
        if (!valor.isEmpty()) clientes[posicao][2] = valor;
        System.out.print("Data de nascimento (" + clientes[posicao][3] + "): ");
        valor = sc.nextLine().trim();
        if (!valor.isEmpty()) clientes[posicao][3] = valor;
        System.out.print("Sexo (" + clientes[posicao][4] + "): ");
        valor = sc.nextLine().trim();
        if (!valor.isEmpty()) clientes[posicao][4] = valor;
        System.out.print("Cidade (" + clientes[posicao][5] + "): ");
        valor = sc.nextLine().trim();
        if (!valor.isEmpty()) clientes[posicao][5] = valor;
        System.out.print("Estado (" + clientes[posicao][6] + "): ");
        valor = sc.nextLine().trim();
        if (!valor.isEmpty()) clientes[posicao][6] = valor;
        System.out.println("Cliente alterado com sucesso!");
    }

    public static String[][] apagarCliente(String[][] clientes, String codigoCliente, Scanner sc) {
        int posicao = buscarClientePorCodigo(clientes, codigoCliente);
        if (posicao == -1) {
            System.out.println("Cliente inexistente!");
            return clientes;
        }
        System.out.println("Cliente encontrado: " + clientes[posicao][CLI_NOME]);
        System.out.print("Confirmar a exclusao do cliente e de todos os seus contatos? (S/N): ");
        String confirmar = sc.nextLine();
        if (!confirmar.equalsIgnoreCase("S") && !confirmar.equalsIgnoreCase("SIM")) {
            System.out.println("Operacao cancelada.");
            return clientes;
        }
        String[][] novaMatriz = new String[clientes.length - 1][8];
        int novoIndice = 0;
        for (int i = 0; i < clientes.length; i++) {
            if (i != posicao) novaMatriz[novoIndice++] = copiarLinha(clientes[i]);
        }
        System.out.println("Cliente excluido com sucesso!");
        return novaMatriz;
    }

    public static void alternarStatusCliente(String[][] clientes, String codigoCliente) {
        int posicao = buscarClientePorCodigo(clientes, codigoCliente);
        if (posicao == -1) {
            System.out.println("Cliente nao encontrado!");
            return;
        }
        if (clientes[posicao][CLI_STATUS].equalsIgnoreCase("ATIVO")) {
            clientes[posicao][CLI_STATUS] = "INATIVO";
            System.out.println("Cliente " + clientes[posicao][CLI_NOME] + " foi INATIVADO.");
        } else {
            clientes[posicao][CLI_STATUS] = "ATIVO";
            System.out.println("Cliente " + clientes[posicao][CLI_NOME] + " foi REATIVADO.");
        }
    }

    public static String[][] removerContatosDoCliente(String[][] contatos, String codigoCliente) {
        String[][] matrizTemporaria = new String[contatos.length][5];
        int destino = 0;
        int removidos = 0;

        for (int i = 0; i < contatos.length; i++) {
            if (contatos[i][CON_CODIGO] != null) {
                if (contatos[i][CON_CODIGO_CLIENTE].equals(codigoCliente)) {
                    removidos++;
                } else {
                    matrizTemporaria[destino] = copiarLinha(contatos[i]);
                    destino++;
                }
            }
        }

        for (int i = 0; i < contatos.length; i++) {
            limparLinha(contatos[i]);
            if (matrizTemporaria[i][CON_CODIGO] != null) {
                contatos[i] = copiarLinha(matrizTemporaria[i]);
            }
        }

        if (removidos > 0) {
            System.out.println("Contatos vinculados ao cliente removidos automaticamente.");
        }
        return contatos;
    }

    public static String[][] menuContatos(String[][] clientes, String[][] contatos, Scanner sc) {
        int opcao;
        do {
            System.out.println("\n===== MENU DE CONTATOS =====");
            System.out.println("1 - Incluir contato");
            System.out.println("2 - Listar contatos");
            System.out.println("3 - Listar contatos de um cliente");
            System.out.println("4 - Alterar contato");
            System.out.println("5 - Apagar contato");
            System.out.println("0 - Voltar");
            opcao = lerInteiro(sc, "Escolha uma opcao: ");
            switch (opcao) {
                case 1: contatos = incluirContato(contatos, clientes, sc); break;
                case 2: listarContatosTabela(contatos, clientes); break;
                case 3: listarContatosPorCliente(contatos, clientes, sc); break;
                case 4: alterarContato(contatos, sc); break;
                case 5: contatos = apagarContato(contatos, sc); break;
                case 0: System.out.println("Voltando ao menu principal..."); break;
                default: System.out.println("Opcao invalida!");
            }
        } while (opcao != 0);
        return contatos;
    }

    public static String[][] aumentarMatrizContatos(String[][] contatos) {
        String[][] novaMatriz = new String[contatos.length + 1][5];
        for (int i = 0; i < contatos.length; i++) novaMatriz[i] = contatos[i];
        return novaMatriz;
    }

    public static String[][] incluirContato(String[][] contatos, String[][] clientes, Scanner sc) {
        System.out.println("\n=== INCLUIR CONTATO ===");
        String codigoCliente = lerNaoVazio(sc, "Codigo do cliente: ");
        int posicaoCliente = buscarClientePorCodigo(clientes, codigoCliente);
        if (posicaoCliente == -1) {
            System.out.println("Cliente nao encontrado. Contato nao incluido.");
            return contatos;
        }
        if (clientes[posicaoCliente][CLI_STATUS].equalsIgnoreCase("INATIVO")) {
            System.out.println("Cliente inativo. Nao e possivel incluir contato.");
            return contatos;
        }
        int linhaVazia = -1;
        for (int i = 0; i < contatos.length; i++) {
            if (contatos[i][CON_CODIGO] == null) { linhaVazia = i; break; }
        }
        if (linhaVazia == -1) {
            contatos = aumentarMatrizContatos(contatos);
            linhaVazia = contatos.length - 1;
        }
        int maior = 0;
        for (int i = 0; i < contatos.length; i++) {
            if (contatos[i][CON_CODIGO] != null) {
                int atual = Integer.parseInt(contatos[i][CON_CODIGO]);
                if (atual > maior) maior = atual;
            }
        }
        String novoCodigo = String.valueOf(maior + 1);
        System.out.println("Cliente encontrado: " + clientes[posicaoCliente][CLI_NOME]);
        System.out.println("Tipos sugeridos: Telefone, WhatsApp, Email, Instagram, Site, LinkedIn, Outro");
        String tipo = lerNaoVazio(sc, "Tipo do contato: ");
        String valor = lerNaoVazio(sc, "Valor do contato: ");
        contatos[linhaVazia][CON_CODIGO] = novoCodigo;
        contatos[linhaVazia][CON_CODIGO_CLIENTE] = codigoCliente;
        contatos[linhaVazia][CON_TIPO] = tipo;
        contatos[linhaVazia][CON_VALOR] = valor;
        contatos[linhaVazia][CON_STATUS] = "ATIVO";
        System.out.println("Contato " + novoCodigo + " incluido com sucesso!");
        return contatos;
    }

    public static void listarContatosTabela(String[][] contatos, String[][] clientes) {
        System.out.println("\n=== LISTA DE CONTATOS ===");
        System.out.printf("%-7s | %-6s | %-20s | %-12s | %-25s | %s%n", "CodCont", "CodCli", "Nome Cliente", "Tipo", "Valor", "Status");
        int total = 0;
        for (int i = 0; i < contatos.length; i++) {
            if (contatos[i][CON_CODIGO] != null) {
                int posicao = buscarClientePorCodigo(clientes, contatos[i][CON_CODIGO_CLIENTE]);
                String nome = posicao == -1 ? "(nao encontrado)" : clientes[posicao][CLI_NOME];
                System.out.printf("%-7s | %-6s | %-20s | %-12s | %-25s | %s%n",
                        contatos[i][0], contatos[i][1], nome, contatos[i][2], contatos[i][3], contatos[i][4]);
                total++;
            }
        }
        if (total == 0) System.out.println("Nenhum contato cadastrado.");
        else System.out.println("Total de contatos: " + total);
    }

    public static void listarContatosPorCliente(String[][] contatos, String[][] clientes, Scanner sc) {
        System.out.println("\\n=== CONTATOS POR CLIENTE ===");
        String codigoCliente = lerNaoVazio(sc, "Codigo do cliente: ");
        int posicaoCliente = buscarClientePorCodigo(clientes, codigoCliente);
        if (posicaoCliente == -1) {
            System.out.println("Cliente inexistente!");
            return;
        }

        System.out.printf("%-7s | %-6s | %-20s | %-12s | %-25s | %s%n",
                "CodCont", "CodCli", "Nome Cliente", "Tipo", "Valor", "Status");
        System.out.println("-----------------------------------------------------------------------------------------------");

        int total = 0;
        for (int i = 0; i < contatos.length; i++) {
            if (contatos[i][CON_CODIGO] != null
                    && contatos[i][CON_CODIGO_CLIENTE].equals(codigoCliente)) {
                System.out.printf("%-7s | %-6s | %-20s | %-12s | %-25s | %s%n",
                        contatos[i][CON_CODIGO],
                        contatos[i][CON_CODIGO_CLIENTE],
                        clientes[posicaoCliente][CLI_NOME],
                        contatos[i][CON_TIPO],
                        contatos[i][CON_VALOR],
                        contatos[i][CON_STATUS]);
                total++;
            }
        }

        if (total == 0) {
            System.out.println("Este cliente nao possui contatos.");
        } else {
            System.out.println("Total de contatos: " + total);
        }
    }

    public static void alterarContato(String[][] contatos, Scanner sc) {
        System.out.println("\n=== ALTERAR CONTATO ===");
        String codigo = lerNaoVazio(sc, "Codigo do contato: ");
        int posicao = buscarContatoPorCodigo(contatos, codigo);
        if (posicao == -1) {
            System.out.println("Contato inexistente!");
            return;
        }
        System.out.println("Tipo atual: " + contatos[posicao][CON_TIPO]);
        System.out.println("Valor atual: " + contatos[posicao][CON_VALOR]);
        contatos[posicao][CON_TIPO] = lerNaoVazio(sc, "Novo tipo: ");
        contatos[posicao][CON_VALOR] = lerNaoVazio(sc, "Novo valor: ");
        System.out.println("Contato alterado com sucesso!");
    }

    public static String[][] apagarContato(String[][] contatos, Scanner sc) {
        String codigo = lerNaoVazio(sc, "Codigo do contato a apagar: ");
        int posicao = buscarContatoPorCodigo(contatos, codigo);
        if (posicao == -1) {
            System.out.println("Contato inexistente!");
            return contatos;
        }
        System.out.println("Contato encontrado: " + contatos[posicao][CON_TIPO] + " - " + contatos[posicao][CON_VALOR]);
        System.out.print("Confirmar a exclusao? (S/N): ");
        String confirmar = sc.nextLine();
        if (!confirmar.equalsIgnoreCase("S") && !confirmar.equalsIgnoreCase("SIM")) {
            System.out.println("Exclusao cancelada.");
            return contatos;
        }
        String[][] novaMatriz = new String[contatos.length - 1][5];
        int indice = 0;
        for (int i = 0; i < contatos.length; i++) if (i != posicao) novaMatriz[indice++] = copiarLinha(contatos[i]);
        System.out.println("Contato excluido com sucesso!");
        return novaMatriz;
    }

    public static void menuRelatorios(String[][] clientes, String[][] contatos, Scanner sc) {
        int opcao;
        do {
            System.out.println("\n===== MENU DE RELATORIOS =====");
            System.out.println("1 - Clientes com total de contatos");
            System.out.println("2 - Sumarizacao");
            System.out.println("3 - Pesquisar cliente por parte do nome");
            System.out.println("4 - Listar contatos por tipo");
            System.out.println("5 - Ordenar contatos por tipo");
            System.out.println("0 - Voltar");
            opcao = lerInteiro(sc, "Escolha uma opcao: ");
            switch (opcao) {
                case 1: relatorioClientesContatos(clientes, contatos); break;
                case 2: relatorioSumarizacao(clientes, contatos); break;
                case 3: pesquisarClientePorParteDoNome(clientes, sc); break;
                case 4: listarContatosPorTipo(contatos, sc); break;
                case 5: ordenarContatosPorTipo(contatos); listarTodosContatos(contatos); break;
                case 0: System.out.println("Voltando ao menu principal."); break;
                default: System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }

    public static int contarContatosDoCliente(String[][] contatos, String codigoCliente) {
        int total = 0;
        for (int i = 0; i < contatos.length; i++) {
            if (contatos[i][CON_CODIGO] != null && contatos[i][CON_CODIGO_CLIENTE].equals(codigoCliente)) total++;
        }
        return total;
    }

    public static void relatorioClientesContatos(String[][] clientes, String[][] contatos) {
        int totalClientes = 0;
        int totalContatos = 0;
        System.out.println("\n=== RELATORIO: CLIENTES E CONTATOS ===");
        System.out.printf("%-6s %-20s %-10s%n", "COD", "NOME", "CONTATOS");
        for (int i = 0; i < clientes.length; i++) {
            if (clientes[i][CLI_CODIGO] != null) {
                int quantidade = contarContatosDoCliente(contatos, clientes[i][CLI_CODIGO]);
                System.out.printf("%-6s %-20s %-10d%n", clientes[i][CLI_CODIGO], clientes[i][CLI_NOME], quantidade);
                totalClientes++;
                totalContatos += quantidade;
            }
        }
        if (totalClientes == 0) System.out.println("Nenhum cliente cadastrado.");
        System.out.println("Total de clientes: " + totalClientes);
        System.out.println("Total de contatos: " + totalContatos);
    }

    public static void relatorioSumarizacao(String[][] clientes, String[][] contatos) {
        int totalClientes = 0;
        int totalContatos = 0;
        int semContato = 0;
        for (int i = 0; i < clientes.length; i++) {
            if (clientes[i][CLI_CODIGO] != null) {
                int quantidade = contarContatosDoCliente(contatos, clientes[i][CLI_CODIGO]);
                totalClientes++;
                totalContatos += quantidade;
                if (quantidade == 0) semContato++;
            }
        }
        double media = totalClientes > 0 ? (double) totalContatos / totalClientes : 0;
        System.out.println("\n=== RELATORIO: SUMARIZACAO ===");
        System.out.println("Total de clientes: " + totalClientes);
        System.out.println("Total de contatos: " + totalContatos);
        System.out.printf("Media de contatos por cliente: %.2f%n", media);
        System.out.println("Clientes sem contato: " + semContato);
        for (int i = 0; i < clientes.length; i++) {
            if (clientes[i][CLI_CODIGO] != null && contarContatosDoCliente(contatos, clientes[i][CLI_CODIGO]) == 0) {
                System.out.println(" - " + clientes[i][CLI_CODIGO] + " " + clientes[i][CLI_NOME]);
            }
        }
    }

    public static void pesquisarClientePorParteDoNome(String[][] clientes, Scanner sc) {
        String parte = lerNaoVazio(sc, "Parte do nome: ").toUpperCase();
        boolean achou = false;
        for (int i = 0; i < clientes.length; i++) {
            if (clientes[i][CLI_CODIGO] != null && clientes[i][CLI_NOME].toUpperCase().contains(parte)) {
                if (!achou) System.out.printf("%-6s %-20s%n", "COD", "NOME");
                System.out.printf("%-6s %-20s%n", clientes[i][CLI_CODIGO], clientes[i][CLI_NOME]);
                achou = true;
            }
        }
        if (!achou) System.out.println("Nenhum cliente encontrado.");
    }

    public static void listarContatosPorTipo(String[][] contatos, Scanner sc) {
        String tipo = lerNaoVazio(sc, "Tipo de contato: ");
        boolean achou = false;
        for (int i = 0; i < contatos.length; i++) {
            if (contatos[i][CON_CODIGO] != null && contatos[i][CON_TIPO].equalsIgnoreCase(tipo)) {
                if (!achou) cabecalhoContatos();
                mostrarLinhaContato(contatos, i);
                achou = true;
            }
        }
        if (!achou) System.out.println("Nenhum contato encontrado.");
    }

    public static void listarTodosContatos(String[][] contatos) {
        boolean achou = false;
        for (int i = 0; i < contatos.length; i++) {
            if (contatos[i][CON_CODIGO] != null) {
                if (!achou) cabecalhoContatos();
                mostrarLinhaContato(contatos, i);
                achou = true;
            }
        }
        if (!achou) System.out.println("Nenhum contato cadastrado.");
    }

    public static void cabecalhoContatos() {
        System.out.printf("%-6s %-10s %-15s %-25s %-10s%n", "COD", "CLIENTE", "TIPO", "CONTATO", "STATUS");
    }

    public static void mostrarLinhaContato(String[][] contatos, int posicao) {
        System.out.printf("%-6s %-10s %-15s %-25s %-10s%n", contatos[posicao][CON_CODIGO],
                contatos[posicao][CON_CODIGO_CLIENTE], contatos[posicao][CON_TIPO], contatos[posicao][CON_VALOR], contatos[posicao][CON_STATUS]);
    }

    public static void ordenarContatosPorTipo(String[][] contatos) {
        for (int i = 0; i < contatos.length - 1; i++) {
            for (int j = 0; j < contatos.length - 1 - i; j++) {
                boolean trocar = false;
                if (contatos[j][CON_CODIGO] == null && contatos[j + 1][CON_CODIGO] != null) trocar = true;
                else if (contatos[j][CON_CODIGO] != null && contatos[j + 1][CON_CODIGO] != null) {
                    trocar = compararNomeCharPorChar(contatos[j][CON_TIPO], contatos[j + 1][CON_TIPO]) > 0;
                }
                if (trocar) trocarLinhas(contatos, j, j + 1);
            }
        }
    }

    public static void ordenarClientesPorNome(String[][] clientes) {
        for (int i = 0; i < clientes.length - 1; i++) {
            for (int j = 0; j < clientes.length - 1 - i; j++) {
                boolean trocar = false;

                if (clientes[j][CLI_CODIGO] == null && clientes[j + 1][CLI_CODIGO] != null) {
                    trocar = true;
                } else if (clientes[j][CLI_CODIGO] != null && clientes[j + 1][CLI_CODIGO] != null) {
                    trocar = compararNomeCharPorChar(
                            clientes[j][CLI_NOME], clientes[j + 1][CLI_NOME]) > 0;
                }

                if (trocar) {
                    trocarLinhas(clientes, j, j + 1);
                }
            }
        }
    }

    public static String[] copiarLinha(String[] linha) {
        if (linha == null) {
            return null;
        }

        String[] copia = new String[linha.length];
        for (int i = 0; i < linha.length; i++) {
            copia[i] = linha[i];
        }
        return copia;
    }

    public static void limparLinha(String[] linha) {
        if (linha != null) {
            for (int i = 0; i < linha.length; i++) {
                linha[i] = null;
            }
        }
    }

    public static int compararNomeCharPorChar(String nome1, String nome2) {
        nome1 = nome1.toUpperCase();
        nome2 = nome2.toUpperCase();
        int indice = 0;
        while (indice < nome1.length() && indice < nome2.length()) {
            if (nome1.charAt(indice) < nome2.charAt(indice)) return -1;
            if (nome1.charAt(indice) > nome2.charAt(indice)) return 1;
            indice++;
        }
        if (nome1.length() < nome2.length()) return -1;
        if (nome1.length() > nome2.length()) return 1;
        return 0;
    }

    public static void trocarLinhas(String[][] matriz, int posicao1, int posicao2) {
        String[] auxiliar = matriz[posicao1];
        matriz[posicao1] = matriz[posicao2];
        matriz[posicao2] = auxiliar;
    }
}
