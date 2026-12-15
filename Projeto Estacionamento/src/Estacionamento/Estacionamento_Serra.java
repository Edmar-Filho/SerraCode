package Estacionamento;

public class Estacionamento_Serra {

    private Veiculo[] vagas = new Veiculo[10];
    private double totalArrecadado;
    private int saidasCarro;
    private int saidasMoto;
    private int saidasCaminhonete;

    public int buscar(String placa) {
        for (int i = 0; i < vagas.length; i++) {
            if (vagas[i] != null && vagas[i].getPlaca().equals(placa)) {
                return i;
            }
        }
        return -1;
    
    }

        private int primeiraVagaLivre() {
        for (int i = 0; i < vagas.length; i++) {
            if (vagas[i] == null) {
                return i;
            }
        }
        return -1;
    }

        public void registrarEntrada(int tipo, String placa, String modelo, int hora) {
        if (placa.isEmpty()) {
            System.out.println("Placa inválida.");
            return;
        }
        Veiculo novo = criarVeiculo(tipo, placa, modelo, hora);
        if (novo == null) {
            System.out.println("Tipo inválido.");
            return;
        }
        if (buscar(placa) != -1) {                       // validação 1
            System.out.println("Placa já cadastrada no pátio.");
            return;
        }
        int vaga = primeiraVagaLivre();
        if (vaga == -1) {                                // validação 2
            System.out.println("Estacionamento lotado.");
            return;
        }
        if (!horaValida(hora)) {                         // validação 3
            return;
        }
        vagas[vaga] = novo;
        System.out.println("Entrada registrada na vaga " + (vaga + 1) + ".");
    }

    private Veiculo criarVeiculo(int tipo, String placa, String modelo, int hora) {
        switch (tipo) {
            case 1:
                return new Carro(placa, modelo, hora);
            case 2:
                return new Moto(placa, modelo, hora);
            case 3:
                return new Caminhonete(placa, modelo, hora);
             default:
                return null;
            }
        }

        //

        public void listar() {
        boolean achou = false;
        for (int i = 0; i < vagas.length; i++) {
            if (vagas[i] != null) {
                System.out.println("Vaga " + (i + 1) + " | " + vagas[i]);
                achou = true;
            }
        }
        if (!achou) {
            System.out.println("Nenhum veículo no pátio.");
        }
    }

    //

    public void listarPorHoraEntrada() {
        int[] ordem = new int[vagas.length];
        int quantidade = 0;
        for (int i = 0; i < vagas.length; i++) {
            if (vagas[i] != null) {
                ordem[quantidade] = i;
                quantidade++;
            }
        }
        if (quantidade == 0) {
            System.out.println("Nenhum veículo no pátio.");
            return;
        }

        boolean trocou = true;
        for (int passada = 0; passada < quantidade - 1 && trocou; passada++) {
            trocou = false;
            for (int j = 0; j < quantidade - 1 - passada; j++) {
                if (vagas[ordem[j]].getHoraEntrada() > vagas[ordem[j + 1]].getHoraEntrada()) {
                    int aux = ordem[j];
                    ordem[j] = ordem[j + 1];
                    ordem[j + 1] = aux;
                    trocou = true;
                }
            }
        }

        for (int k = 0; k < quantidade; k++) {
            System.out.println("Vaga " + (ordem[k] + 1) + " | " + vagas[ordem[k]]);
        }
    }

    //

    public void consultar(String placa) {
        int vaga = buscar(placa);
        if (vaga == -1) {                                // validação 5
            System.out.println("Veículo não encontrado.");
            return;
        }
        System.out.println("Vaga " + (vaga + 1) + " | " + vagas[vaga]);
    }

    //

    public void registrarSaida(String placa, int horaSaida) {
        int vaga = buscar(placa);
        if (vaga == -1) {                                // validação 5
            System.out.println("Veículo não encontrado.");
            return;
        }
        if (!horaValida(horaSaida)) {                    // validação 3
            return;
        }
        Veiculo veiculo = vagas[vaga];
        if (horaSaida < veiculo.getHoraEntrada()) {      // validação 4
            System.out.println("Hora de saída anterior à hora de entrada.");
            return;
        }

        int horas = horaSaida - veiculo.getHoraEntrada();
        if (horas == 0) {                                // saiu na mesma hora: cobra 1 hora
            horas = 1;
        }

        double valor = veiculo.calcularValor(horas);     // polimorfismo: sem testar o tipo
        totalArrecadado += valor;
        contarSaida(veiculo);
        vagas[vaga] = null;

        System.out.println(veiculo.getTipo() + " " + veiculo.getPlaca() + " | " + horas
                + " h | Valor a pagar " + formatarValor(valor));
    }

    private void contarSaida(Veiculo veiculo) {
        if (veiculo instanceof Carro) {
            saidasCarro++;
        } else if (veiculo instanceof Moto) {
            saidasMoto++;
        } else if (veiculo instanceof Caminhonete) {
            saidasCaminhonete++;
        }
    }

    public void relatorio() {
        int noPatio = 0;
        for (int i = 0; i < vagas.length; i++) {
            if (vagas[i] != null) {
                noPatio++;
            }
        }
        System.out.println("=== Relatório do dia ===");
        System.out.println("Total arrecadadoR$: " + (totalArrecadado));
        System.out.println("Saídas de carros: " + saidasCarro);
        System.out.println("Saídas de motos: " + saidasMoto);
        System.out.println("Saídas de caminhonetes: " + saidasCaminhonete);
        System.out.println("Veículos no pátio: " + noPatio);
        System.out.println("Vagas livres: " + (vagas.length - noPatio));
    }

    private boolean horaValida(int hora) {
        if (hora < 0 || hora > 23) {
            System.out.println("Hora inválida. Aceita somente horas de 0 a 23.");
            return false;
        }
        return true;
    }

    private String formatarValor(double valor) {  
        return String.format("R$: %.2f", valor);
    }

}

