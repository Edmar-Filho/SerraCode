package Estacionamento;

public class Carro extends Veiculo{

    private static final double Prim_Hora = 10.00;
    private static final double Hora_Adc = 5.00;

    public Carro(String placa, String modelo, int horaEntrada){
        super(placa, modelo, horaEntrada);
    
    }

    @Override
    public String getTipo(){
        return "Carro";
    }

    @Override
    public double calcularValor(int horas) {
        return Prim_Hora + (horas - 1) * Hora_Adc;
    }

}
