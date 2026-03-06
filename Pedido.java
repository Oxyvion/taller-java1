package pedidos;

public class Pedido {

    private int idPedido;
    private double montoCompra;
    private double distanciaKm;

    public Pedido(int idPedido, double montoCompra, double distanciaKm) {

        this.idPedido = idPedido;

        if (montoCompra >= 0) {
            this.montoCompra = montoCompra;
        } else {
            this.montoCompra = 0;
        }

        if (distanciaKm >= 0) {
            this.distanciaKm = distanciaKm;
        } else {
            this.distanciaKm = 0;
        }
    }

    public double getMontoCompra() {
        return montoCompra;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    // sobreescribir
    public double costoEnvio() {
        return 0;
    }

    // total = compra + envío
    public double calcularTotal() {
        return montoCompra + costoEnvio();
    }
}