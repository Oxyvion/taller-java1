package pedidos;

public class EnvioEstandar extends Pedido {

    public EnvioEstandar(int idPedido, double montoCompra, double distanciaKm) {
        super(idPedido, montoCompra, distanciaKm);
    }

    @Override
    public double costoEnvio() {

        if (getMontoCompra() > 100) {
            return 0;
        } else {
            return 10;
        }
    }
}