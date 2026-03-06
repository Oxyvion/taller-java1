package pedidos;

public class EnvioExpress extends Pedido {

    public EnvioExpress(int idPedido, double montoCompra, double distanciaKm) {
        super(idPedido, montoCompra, distanciaKm);
    }

    @Override
    public double costoEnvio() {

        double bloques = Math.ceil(getDistanciaKm() / 10);

        return bloques * 5;
    }
}