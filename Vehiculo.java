package estacionamiento;

public class Vehiculo {

    private String placa;
    private int horaEntrada;
    private double tarifaBase;

    public Vehiculo(String placa, int horaEntrada, double tarifaBase) {
        this.placa = placa;
        setHoraEntrada(horaEntrada);
        this.tarifaBase = tarifaBase;
    }

    // getter
    public int getHoraEntrada() {
        return horaEntrada;
    }

    public double getTarifaBase() {
        return tarifaBase;
    }

    public String getPlaca() {
        return placa;
    }

    public void setHoraEntrada(int horaEntrada) {

        if (horaEntrada >= 0 && horaEntrada <= 23) {
            this.horaEntrada = horaEntrada;
        } else {
            System.out.println("Hora inválida. Debe estar entre 0 y 23");
        }
    }

    public double calcularCobro(int horaSalida) {

        int horas = horaSalida - horaEntrada;
        return horas * tarifaBase;
    }
}