Main completo com as regras de negocio

package Main;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import Classes.Apartamento;
import Classes.Casa;
import Classes.Cliente;
import Classes.Endereco;
import Classes.FormaPagamento;
import Classes.Funcionario;
import Classes.Imovel;
import Classes.Locacao;
import Classes.SalaComercial;
import Classes.StatusImovel;
import Classes.Terreno;
import Classes.Transacao;
import Classes.Venda;
import service.Imobiliaria;

public class Main {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Imobiliaria imobiliaria = new Imobiliaria();

        cadastrarDadosDeExemplo(imobiliaria);

        int opcao = -1;

        do {
            exibirMenu();

            try {
                opcao = lerInteiro(leitor, "Escolha: ");

                switch (opcao) {
                    case 1:
                        listarImoveis(imobiliaria);
                        break;

                    case 2:
                        buscarPorBairro(leitor, imobiliaria);
                        break;

                    case 3:
                        listarDisponiveisParaVenda(imobiliaria);
                        break;

                    case 4:
                        listarDisponiveisParaLocacao(imobiliaria);
                        break;

                    case 5:
                        registrarVenda(leitor, imobiliaria);
                        break;

                    case 6:
                        registrarLocacao(leitor, imobiliaria);
                        break;

                    case 7:
                        listarTransacoes(imobiliaria);
                        break;

                    case 8:
                        consultarSalario(leitor, imobiliaria);
                        break;

                    case 9:
                        cadastrarCliente(leitor, imobiliaria);
                        break;

                    case 10:
                        cadastrarFuncionario(leitor, imobiliaria);
                        break;

                    case 11:
                        cadastrarImovel(leitor, imobiliaria);
                        break;

                    case 12:
                        cadastrarFiador(leitor, imobiliaria);
                        break;

                    case 13:
                        adicionarIndicacao(leitor, imobiliaria);
                        break;

                    case 0:
                        System.out.println("Encerrando o sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida. Escolha uma opção do menu.");
                }

            } catch (IllegalArgumentException | DateTimeParseException e) {
                System.out.println("Erro: " + e.getMessage());

            } catch (Exception e) {
                System.out.println("Não foi possível concluir a operação: " + e.getMessage());
            }

            if (opcao != 0) {
                System.out.println();
            }

        } while (opcao != 0);

        leitor.close();
    }

    private static void exibirMenu() {
        System.out.println("\n IMOBILIÁRIA ");
        System.out.println("1. Listar imóveis");
        System.out.println("2. Buscar imóveis por bairro");
        System.out.println("3. Listar imóveis disponíveis para venda");
        System.out.println("4. Listar imóveis disponíveis para locação");
        System.out.println("5. Registrar venda");
        System.out.println("6. Registrar locação");
        System.out.println("7. Listar transações");
        System.out.println("8. Consultar salário de funcionário");
        System.out.println("9. Cadastrar cliente");
        System.out.println("10. Cadastrar funcionário");
        System.out.println("11. Cadastrar imóvel");
        System.out.println("12. Cadastrar fiador para um cliente");
        System.out.println("13. Adicionar indicação a um cliente");
        System.out.println("0. Sair");
    }

    private static void listarImoveis(Imobiliaria imobiliaria) {
        if (imobiliaria.getImoveis().isEmpty()) {
            System.out.println("Não existem imóveis cadastrados.");
            return;
        }

        imobiliaria.getImoveis().forEach(imovel ->
                System.out.println("\n" + imovel.getResumo()));
    }

    private static void buscarPorBairro(
            Scanner leitor, Imobiliaria imobiliaria) {

        String bairro = lerTexto(leitor, "Bairro: ");

        List<Imovel> encontrados =
                imobiliaria.buscarImoveisPorBairro(bairro);

        if (encontrados.isEmpty()) {
            System.out.println("Nenhum imóvel encontrado nesse bairro.");
            return;
        }

        encontrados.forEach(imovel ->
                System.out.println("\n" + imovel.getResumo()));
    }

    private static void listarDisponiveisParaVenda(
            Imobiliaria imobiliaria) {

        List<Imovel> disponiveis =
                imobiliaria.listarDisponiveisParaVenda();

        if (disponiveis.isEmpty()) {
            System.out.println("Não existem imóveis disponíveis para venda.");
            return;
        }

        disponiveis.forEach(imovel ->
                System.out.println("\n" + imovel.getResumo()));
    }

    private static void listarDisponiveisParaLocacao(
            Imobiliaria imobiliaria) {

        List<Imovel> disponiveis =
                imobiliaria.listarDisponiveisParaLocacao();

        if (disponiveis.isEmpty()) {
            System.out.println("Não existem imóveis disponíveis para locação.");
            return;
        }

        disponiveis.forEach(imovel ->
                System.out.println("\n" + imovel.getResumo()));
    }

    private static void registrarVenda(
            Scanner leitor, Imobiliaria imobiliaria) {

        System.out.println("\n REGISTRAR VENDA ");

        String codigo = lerTexto(leitor, "Código do imóvel: ");
        Imovel imovel = imobiliaria.buscarImovelPorCodigo(codigo);

        String cpfComprador =
                lerTexto(leitor, "CPF do comprador: ");

        Cliente comprador =
                imobiliaria.buscarClientePorCpf(cpfComprador);

        String cpfFuncionario =
                lerTexto(leitor, "CPF do funcionário responsável: ");

        Funcionario funcionario =
                imobiliaria.buscarFuncionarioPorCpf(cpfFuncionario);

        double valorVenda =
                lerDouble(leitor, "Valor da venda: R$ ");

        double comissao =
                lerDouble(leitor, "Comissão da imobiliária: R$ ");

        FormaPagamento formaPagamento =
                lerFormaPagamento(leitor);

        Venda venda = imobiliaria.realizarVenda(
                imovel,
                comprador,
                funcionario,
                valorVenda,
                comissao,
                formaPagamento
        );

        System.out.println("\nVenda registrada com sucesso!");
        System.out.println(venda.getResumo());
    }

    private static void registrarLocacao(
            Scanner leitor, Imobiliaria imobiliaria) {

        System.out.println("\n REGISTRAR LOCAÇÃO ");

        String codigo = lerTexto(leitor, "Código do imóvel: ");
        Imovel imovel = imobiliaria.buscarImovelPorCodigo(codigo);

        String cpfLocatario =
                lerTexto(leitor, "CPF do locatário: ");

        Cliente locatario =
                imobiliaria.buscarClientePorCpf(cpfLocatario);

        String cpfFuncionario =
                lerTexto(leitor, "CPF do funcionário responsável: ");

        Funcionario funcionario =
                imobiliaria.buscarFuncionarioPorCpf(cpfFuncionario);

        double valorAluguel =
                lerDouble(leitor, "Valor do aluguel: R$ ");

        double comissao =
                lerDouble(leitor, "Comissão da imobiliária: R$ ");

        FormaPagamento formaPagamento =
                lerFormaPagamento(leitor);

        Locacao locacao = imobiliaria.realizarLocacao(
                imovel,
                locatario,
                funcionario,
                valorAluguel,
                comissao,
                formaPagamento
        );

        System.out.println("\nLocação registrada com sucesso!");
        System.out.println(locacao.getResumo());
    }

    private static void listarTransacoes(Imobiliaria imobiliaria) {

        if (imobiliaria.getTransacoes().isEmpty()) {
            System.out.println("Ainda não existem transações registradas.");
            return;
        }

        for (Transacao transacao : imobiliaria.getTransacoes()) {
            System.out.println("\n" + transacao.getResumo());
        }
    }

    private static void consultarSalario(
            Scanner leitor, Imobiliaria imobiliaria) {

        String cpf = lerTexto(leitor, "CPF do funcionário: ");

        Funcionario funcionario =
                imobiliaria.buscarFuncionarioPorCpf(cpf);

        if (funcionario == null) {
            System.out.println("Funcionário não encontrado.");
            return;
        }

        System.out.printf(
                "Salário atual: R$ %.2f%n",
                funcionario.calcularSalario()
        );
    }

    private static void cadastrarCliente(
            Scanner leitor, Imobiliaria imobiliaria) {

        System.out.println("\n CADASTRAR CLIENTE ");

        String cpf = lerTexto(leitor, "CPF: ");
        String nome = lerTexto(leitor, "Nome completo: ");
        String endereco = lerTexto(leitor, "Endereço: ");
        String telefone = lerTexto(leitor, "Telefone principal: ");
        String email = lerTexto(leitor, "E-mail: ");
        String sexo = lerTexto(leitor, "Sexo: ");
        String estadoCivil = lerTexto(leitor, "Estado civil: ");
        String profissao = lerTexto(leitor, "Profissão: ");

        Cliente cliente = new Cliente(
                cpf,
                nome,
                endereco,
                telefone,
                email,
                sexo,
                estadoCivil,
                profissao
        );

        imobiliaria.cadastrarCliente(cliente);

        System.out.println("Cliente cadastrado com sucesso!");
    }

    private static void cadastrarFuncionario(
            Scanner leitor, Imobiliaria imobiliaria) {

        System.out.println("\n CADASTRAR FUNCIONÁRIO ");

        String cpf = lerTexto(leitor, "CPF: ");
        String nome = lerTexto(leitor, "Nome completo: ");
        String endereco = lerTexto(leitor, "Endereço: ");
        String telefoneContato =
                lerTexto(leitor, "Telefone de contato: ");

        String email = lerTexto(leitor, "E-mail: ");
        String sexo = lerTexto(leitor, "Sexo: ");
        String estadoCivil = lerTexto(leitor, "Estado civil: ");
        String profissao = lerTexto(leitor, "Profissão: ");

        String telefone =
                lerTexto(leitor, "Telefone adicional: ");

        String celular =
                lerTexto(leitor, "Celular: ");

        LocalDate dataIngresso =
                lerData(leitor, "Data de ingresso (AAAA-MM-DD): ");

        String cargo = lerTexto(leitor, "Cargo: ");

        double salarioBase =
                lerDouble(leitor, "Salário-base: R$ ");

        double percentualComissao =
                lerDouble(leitor, "Percentual de comissão (%): ");

        String usuario =
                lerTexto(leitor, "Usuário de acesso: ");

        String senha =
                lerTexto(leitor, "Senha: ");

        Funcionario funcionario = new Funcionario(
                cpf,
                nome,
                endereco,
                telefoneContato,
                email,
                sexo,
                estadoCivil,
                profissao,
                telefone,
                celular,
                dataIngresso,
                cargo,
                salarioBase,
                percentualComissao,
                usuario,
                senha
        );

        imobiliaria.cadastrarFuncionario(funcionario);

        System.out.println("Funcionário cadastrado com sucesso!");
    }

    private static void cadastrarImovel(
            Scanner leitor, Imobiliaria imobiliaria) {

        System.out.println("\n--- CADASTRAR IMÓVEL ---");
        System.out.println("Tipo de imóvel:");
        System.out.println("1. Casa");
        System.out.println("2. Apartamento");
        System.out.println("3. Terreno");
        System.out.println("4. Sala comercial");

        int tipo = lerInteiro(leitor, "Escolha o tipo: ");

        String codigo =
                lerTexto(leitor, "Código do imóvel: ");

        System.out.println("\n--- ENDEREÇO ---");

        String logradouro =
                lerTexto(leitor, "Logradouro: ");

        String numero =
                lerTexto(leitor, "Número: ");

        String complemento =
                lerTexto(leitor, "Complemento (ou deixe vazio): ");

        String bairro =
                lerTexto(leitor, "Bairro: ");

        String cidade =
                lerTexto(leitor, "Cidade: ");

        String estado =
                lerTexto(leitor, "Estado (UF): ");

        String cep =
                lerTexto(leitor, "CEP: ");

        Endereco endereco = new Endereco(
                logradouro,
                numero,
                complemento,
                bairro,
                cidade,
                estado,
                cep
        );

        LocalDate dataConstrucao =
                lerData(leitor, "Data de construção (AAAA-MM-DD): ");

        LocalDate dataDisponibilizacao =
                lerData(leitor, "Data de disponibilização (AAAA-MM-DD): ");

        System.out.println("\nStatus inicial:");
        System.out.println("1. Disponível para venda");
        System.out.println("2. Disponível para locação");

        int opcaoStatus = lerInteiro(leitor, "Escolha: ");

        StatusImovel status;

        if (opcaoStatus == 1) {
            status = StatusImovel.DISPONIVEL_VENDA;

        } else if (opcaoStatus == 2) {
            status = StatusImovel.DISPONIVEL_LOCACAO;

        } else {
            throw new IllegalArgumentException(
                    "Status inicial inválido."
            );
        }

        double valorSugerido =
                lerDouble(leitor, "Valor sugerido: R$ ");

        Imovel imovel;

        switch (tipo) {

            case 1:
            case 2:

                int quartos =
                        lerInteiro(leitor, "Quantidade de quartos: ");

                int suites =
                        lerInteiro(leitor, "Quantidade de suítes: ");

                int salasEstar =
                        lerInteiro(leitor, "Quantidade de salas de estar: ");

                int salasJantar =
                        lerInteiro(leitor, "Quantidade de salas de jantar: ");

                int vagasGaragem =
                        lerInteiro(leitor, "Quantidade de vagas de garagem: ");

                double areaResidencial =
                        lerDouble(leitor, "Área em m²: ");

                boolean armarioEmbutido =
                        lerBooleano(leitor, "Possui armário embutido?");

                String descricao =
                        lerTexto(leitor, "Descrição: ");

                if (tipo == 1) {

                    imovel = new Casa(
                            codigo,
                            endereco,
                            dataConstrucao,
                            dataDisponibilizacao,
                            status,
                            valorSugerido,
                            quartos,
                            suites,
                            salasEstar,
                            salasJantar,
                            vagasGaragem,
                            areaResidencial,
                            armarioEmbutido,
                            descricao
                    );

                } else {

                    int andar =
                            lerInteiro(leitor, "Andar: ");

                    double condominio =
                            lerDouble(leitor, "Valor do condomínio: R$ ");

                    boolean portaria24Horas =
                            lerBooleano(leitor, "Possui portaria 24 horas?");

                    imovel = new Apartamento(
                            codigo,
                            endereco,
                            dataConstrucao,
                            dataDisponibilizacao,
                            status,
                            valorSugerido,
                            quartos,
                            suites,
                            salasEstar,
                            salasJantar,
                            vagasGaragem,
                            areaResidencial,
                            armarioEmbutido,
                            descricao,
                            andar,
                            condominio,
                            portaria24Horas
                    );
                }

                break;

            case 3:

                double areaTerreno =
                        lerDouble(leitor, "Área do terreno em m²: ");

                double largura =
                        lerDouble(leitor, "Largura do terreno em metros: ");

                double comprimento =
                        lerDouble(leitor, "Comprimento do terreno em metros: ");

                boolean acliveOuDeclive =
                        lerBooleano(leitor, "Possui aclive ou declive?");

                imovel = new Terreno(
                        codigo,
                        endereco,
                        dataConstrucao,
                        dataDisponibilizacao,
                        status,
                        valorSugerido,
                        areaTerreno,
                        largura,
                        comprimento,
                        acliveOuDeclive
                );

                break;

            case 4:

                double areaSala =
                        lerDouble(leitor, "Área da sala em m²: ");

                int banheiros =
                        lerInteiro(leitor, "Quantidade de banheiros: ");

                int comodos =
                        lerInteiro(leitor, "Quantidade de cômodos: ");

                imovel = new SalaComercial(
                        codigo,
                        endereco,
                        dataConstrucao,
                        dataDisponibilizacao,
                        status,
                        valorSugerido,
                        areaSala,
                        banheiros,
                        comodos
                );

                break;

            default:
                throw new IllegalArgumentException(
                        "Tipo de imóvel inválido."
                );
        }

        String cpfProprietario =
                lerTexto(leitor, "CPF de um proprietário cadastrado: ");

        Cliente proprietario =
                imobiliaria.buscarClientePorCpf(cpfProprietario);

        if (proprietario == null) {
            throw new IllegalArgumentException(
                    "Não foi encontrado cliente com esse CPF. O imóvel não foi cadastrado."
            );
        }

        imovel.adicionarProprietario(proprietario);

        imobiliaria.cadastrarImovel(imovel);

        System.out.println("Imóvel cadastrado com sucesso!");
        System.out.println(imovel.getResumo());
    }

    private static void cadastrarFiador(
            Scanner leitor, Imobiliaria imobiliaria) {

        System.out.println("\n--- CADASTRAR FIADOR ---");

        String cpfCliente =
                lerTexto(leitor, "CPF do cliente/locatário: ");

        Cliente cliente =
                imobiliaria.buscarClientePorCpf(cpfCliente);

        if (cliente == null) {
            throw new IllegalArgumentException(
                    "Cliente não encontrado."
            );
        }

        String cpfFiador =
                lerTexto(leitor, "CPF do fiador: ");

        Cliente fiador =
                imobiliaria.buscarClientePorCpf(cpfFiador);

        if (fiador == null) {
            throw new IllegalArgumentException(
                    "O fiador precisa estar cadastrado como cliente."
            );
        }

        if (cliente == fiador) {
            throw new IllegalArgumentException(
                    "O cliente não pode ser seu próprio fiador."
            );
        }

        cliente.adicionarFiador(fiador);

        System.out.println(
                "Fiador associado ao cliente com sucesso."
        );
    }

    private static void adicionarIndicacao(
            Scanner leitor, Imobiliaria imobiliaria) {

        System.out.println("\n ADICIONAR INDICAÇÃO ");

        String cpf =
                lerTexto(leitor, "CPF do cliente: ");

        Cliente cliente =
                imobiliaria.buscarClientePorCpf(cpf);

        if (cliente == null) {
            throw new IllegalArgumentException(
                    "Cliente não encontrado."
            );
        }

        String indicacao = lerTexto(leitor, "Nome ou contato da indicação: ");

        cliente.adicionarIndicacao(indicacao);

        System.out.println("Indicação adicionada com sucesso!");

        System.out.println(
                "Total de indicações: "
                + cliente.getIndicacoes().size()
        );
    }

    private static FormaPagamento lerFormaPagamento(
            Scanner leitor) {

        System.out.println("\nForma de pagamento:");
        System.out.println("1. Dinheiro");
        System.out.println("2. PIX");
        System.out.println("3. Transferência");
        System.out.println("4. Cartão");
        System.out.println("5. Financiamento");

        int opcao = lerInteiro(leitor, "Escolha: ");

        switch (opcao) {

            case 1:
                return FormaPagamento.DINHEIRO;

            case 2:
                return FormaPagamento.PIX;

            case 3:
                return FormaPagamento.TRANSFERENCIA;

            case 4:
                return FormaPagamento.CARTAO;

            case 5:
                return FormaPagamento.FINANCIAMENTO;

            default:
                throw new IllegalArgumentException(
                        "Forma de pagamento inválida."
                );
        }
    }

    private static String lerTexto(
            Scanner leitor, String mensagem) {

        System.out.print(mensagem);

        return leitor.nextLine().trim();
    }

    private static int lerInteiro(
            Scanner leitor, String mensagem) {

        while (true) {

            String entrada = lerTexto(leitor, mensagem);

            try {
                return Integer.parseInt(entrada);

            } catch (NumberFormatException e) {
                System.out.println(
                        "Digite um número inteiro válido."
                );
            }
        }
    }

    private static double lerDouble(
            Scanner leitor, String mensagem) {

        while (true) {

            String entrada = lerTexto(leitor, mensagem);

            try {

                if (entrada.contains(",")) {
                    entrada = entrada.replace(".", "")
                                     .replace(",", ".");
                }

                return Double.parseDouble(entrada);

            } catch (NumberFormatException e) {

                System.out.println(
                        "Digite um valor numérico válido. Exemplo: 1500,50."
                );
            }
        }
    }

    private static LocalDate lerData(
            Scanner leitor, String mensagem) {

        while (true) {

            String entrada = lerTexto(leitor, mensagem);

            try {
                return LocalDate.parse(entrada);

            } catch (DateTimeParseException e) {

                System.out.println(
                        "Data inválida. Utilize o formato AAAA-MM-DD, "
                        + "por exemplo 2026-12-15."
                );
            }
        }
    }

    private static boolean lerBooleano(
            Scanner leitor, String pergunta) {

        System.out.println(pergunta);
        System.out.println("1. Sim");
        System.out.println("2. Não");

        int opcao = lerInteiro(leitor, "Escolha: ");

        if (opcao == 1) {
            return true;
        }

        if (opcao == 2) {
            return false;
        }

        throw new IllegalArgumentException(
                "Escolha inválida. Informe 1 para Sim ou 2 para Não."
        );
    }





































    private static void cadastrarDadosDeExemplo(
            Imobiliaria imobiliaria) {

        Cliente proprietario = new Cliente(
                "11111111111",
                "Mariah Souza",
                "Rua A, 100",
                "94990000001",
                "mariah@email.com",
                "F",
                "Casada",
                "Comerciante"
        );

        Cliente comprador = new Cliente(
                "33333333333",
                "Pedro Alves",
                "Rua C, 300",
                "94990000003",
                "pedro@email.com",
                "M",
                "Solteiro",
                "Analista"
        );

        Cliente locataria = new Cliente(
                "44444444444",
                "Ana Lima",
                "Rua D, 400",
                "94990000004",
                "ana@email.com",
                "F",
                "Solteira",
                "Professora"
        );

        Cliente fiador = new Cliente(
                "55555555555",
                "João Lima",
                "Rua E, 500",
                "94990000005",
                "joao@email.com",
                "M",
                "Casado",
                "Comerciante"
        );

        locataria.adicionarFiador(fiador);

        locataria.adicionarIndicacao(
                "Carlos Silva - 94990000006"
        );

        locataria.adicionarIndicacao(
                "Mariana Souza - 94990000007"
        );

        Funcionario funcionario = new Funcionario(
                "66666666666",
                "Lucas Mendes",
                "Rua F, 600",
                "94990000008",
                "lucas@imobiliaria.com",
                "M",
                "Solteiro",
                "Corretor",
                "9433000001",
                "94990000008",
                LocalDate.now(),
                "Corretor",
                2000.00,
                20.0,
                "lucas",
                "senha123"
        );

        imobiliaria.cadastrarCliente(proprietario);
        imobiliaria.cadastrarCliente(comprador);
        imobiliaria.cadastrarCliente(locataria);
        imobiliaria.cadastrarCliente(fiador);

        imobiliaria.cadastrarFuncionario(funcionario);

        Casa casa = new Casa(
                "IMO001",
                new Endereco(
                        "Rua das Flores",
                        "120",
                        "",
                        "Nova Marabá",
                        "Marabá",
                        "PA",
                        "68500-000"
                ),
                LocalDate.of(2010, 5, 10),
                LocalDate.now(),
                StatusImovel.DISPONIVEL_VENDA,
                350000.00,
                3,
                1,
                1,
                1,
                2,
                150.0,
                true,
                "Casa próxima a comércios."
        );

        casa.adicionarProprietario(proprietario);

        imobiliaria.cadastrarImovel(casa);

        Apartamento apartamento = new Apartamento(
                "IMO002",
                new Endereco(
                        "Avenida Principal",
                        "500",
                        "Apto 302",
                        "Cidade Nova",
                        "Marabá",
                        "PA",
                        "68501-000"
                ),
                LocalDate.of(2018, 3, 20),
                LocalDate.now(),
                StatusImovel.DISPONIVEL_LOCACAO,
                1800.00,
                2,
                1,
                1,
                1,
                1,
                75.0,
                true,
                "Apartamento disponível para locação.",
                3,
                350.00,
                true
        );

        apartamento.adicionarProprietario(proprietario);

        imobiliaria.cadastrarImovel(apartamento);
    }
}
