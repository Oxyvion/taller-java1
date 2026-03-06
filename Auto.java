package estacionamiento;

public class Auto extends Vehiculo {

    private boolean esElectrico;

    public Auto(String placa, int horaEntrada, double tarifaBase, boolean esElectrico) {
        super(placa, horaEntrada, tarifaBase);
        this.esElectrico = esElectrico;
    }

    // Polimorfismo
    @Override
    public double calcularCobro(int horaSalida) {

        double total = super.calcularCobro(horaSalida);

        if (esElectrico) {
            total = total * 0.75; // 25% descuento
        }

        return total;
    }
}