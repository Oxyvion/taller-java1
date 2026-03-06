package pedidos;

import javax.swing.JOptionPane;

public class MainPedidos {

    public static void main(String[] args) {

        int id = Integer.parseInt(
                JOptionPane.showInputDialog("Ingrese ID del pedido:")
        );

        double monto = Double.parseDouble(
                JOptionPane.showInputDialog("Ingrese monto de la compra:")
        );

        double distancia = Double.parseDouble(
                JOptionPane.showInputDialog("Ingrese distancia en km:")
        );

        String tipo = JOptionPane.showInputDialog(
                "Tipo de envío:\n1. Express\n2. Estandar"
        );

        double total;

        if (tipo.equals("1")) {

            EnvioExpress pedido = new EnvioExpress(id, monto, distancia);

            total = pedido.calcularTotal();

        } else {

            EnvioEstandar pedido = new EnvioEstandar(id, monto, distancia);

            total = pedido.calcularTotal();
        }

        JOptionPane.showMessageDialog(null,
                "Total a pagar: $" + total);
    }
}