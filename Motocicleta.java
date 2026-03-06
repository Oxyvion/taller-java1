package estacionamiento;

public class Motocicleta extends Vehiculo {

    public Motocicleta(String placa, int horaEntrada, double tarifaBase) {
        super(placa, horaEntrada, tarifaBase);
    }

    @Override
    public double calcularCobro(int horaSalida) {

        double total = super.calcularCobro(horaSalida);

        return total + 2.0; // recargo de seguro
    }
}