package Estacionamento;

public class Veiculo {
    private String placa;
    private String modelo;
    private int horaEntrada;

    public Veiculo(String placa, String modelo, int horaEntrada) {
        this.placa = placa;
        this.modelo = modelo;
        this.horaEntrada = horaEntrada;
    }

    public String getPlaca() {
        return placa;
    }

    public String getModelo() {
        return modelo;
    }

    public int getHoraEntrada() {
        return horaEntrada;
    }

    public String getTipo() {
        return "Veículo";
    }

    public double calcularValor(int horas) {
        return 0;
    }

    @Override
    public String toString() {
        return getTipo() + " | Placa: " + placa + " | Modelo: " + modelo
                + " | Entrada: " + horaEntrada + " h";
    }
}
