package Estacionamento;

public class Moto extends Veiculo{

    private static final double Prim_Hora = 6.00;
    private static final double Hora_Adc = 3.00;

    public Moto(String placa, String modelo, int horaEntrada){
        super(placa, modelo, horaEntrada);
    
    }

    @Override
    public String getTipo(){
        return "Moto";
    }

    @Override
    public double calcularValor(int horas) {
        return Prim_Hora + (horas - 1) * Hora_Adc;
    }

}
