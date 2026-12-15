package Estacionamento;

public class Caminhonete extends Veiculo {

    private static final double Prim_Hora = 15.00;
    private static final double Hora_Adc = 7.00;

    public Caminhonete(String placa, String modelo, int horaEntrada){
        super(placa, modelo, horaEntrada);
    
    }

    @Override
    public String getTipo(){
        return "Caminhonete";
    }

    @Override
    public double calcularValor(int horas) {
        return Prim_Hora + (horas - 1) * Hora_Adc;
    }

}
