package Estacionamento;

import java.util.Scanner;

public class Sistema_Serra {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        
        Estacionamento_Serra estacionamento = new Estacionamento_Serra();
        int opcao;

        do {
            mostrarMenu();
            opcao = lerInteiro("Opção: ");

            switch (opcao) {
                case 1:
                    registrarEntrada(estacionamento);
                    break;
                case 2:
                    estacionamento.listar();
                    break;
                case 3:
                    estacionamento.consultar(lerPlaca());
                    break;
                case 4:
                    registrarSaida(estacionamento);
                    break;
                case 5:
                    estacionamento.relatorio();
                    break;
                case 6:
                    estacionamento.listarPorHoraEntrada();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
            System.out.println();
        } while (opcao != 0);

        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("===== ESTACIONAMENTO =====");
        System.out.println("1 - Registrar entrada");
        System.out.println("2 - Listar veículos no pátio");
        System.out.println("3 - Buscar veículo pela placa");
        System.out.println("4 - Registrar saída");
        System.out.println("5 - Relatório do dia");
        System.out.println("6 - Listar pátio por hora de entrada");
        System.out.println("0 - Sair");
    }

    private static void registrarEntrada(Estacionamento_Serra estacionamento) {
        int tipo = lerInteiro("Tipo (1 - Carro, 2 - Moto, 3 - Caminhonete): ");
        String placa = lerPlaca();
        String modelo = lerTexto("Modelo: ");
        int hora = lerInteiro("Hora de entrada (0 a 23): ");
        estacionamento.registrarEntrada(tipo, placa, modelo, hora);
    }

    private static void registrarSaida(Estacionamento_Serra estacionamento) {
        String placa = lerPlaca();
        int hora = lerInteiro("Hora de saída (0 a 23): ");
        estacionamento.registrarSaida(placa, hora);
    }
    private static int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        int valor = -1;
        if (sc.hasNextInt()) {
            valor = sc.nextInt();
        }
        sc.nextLine();
        return valor;
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return sc.nextLine().trim();
    }


    private static String lerPlaca() {
        return lerTexto("Placa: ").toUpperCase();
    }
}
