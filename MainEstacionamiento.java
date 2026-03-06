package estacionamiento;

import javax.swing.JOptionPane;

public class MainEstacionamiento {

    public static void main(String[] args) {

        String placa = JOptionPane.showInputDialog("Ingrese la placa:");

        int horaEntrada = Integer.parseInt(
                JOptionPane.showInputDialog("Hora de entrada (0-23):")
        );

        int horaSalida = Integer.parseInt(
                JOptionPane.showInputDialog("Hora de salida (0-23):")
        );

        double tarifa = Double.parseDouble(
                JOptionPane.showInputDialog("Tarifa por hora:")
        );

        String tipo = JOptionPane.showInputDialog(
                "Tipo de vehículo:\n1. Auto\n2. Motocicleta"
        );

        double total = 0;

        if (tipo.equals("1")) {

            int electrico = Integer.parseInt(
                    JOptionPane.showInputDialog("¿Es eléctrico?\n1. Si\n2. No")
            );

            boolean esElectrico = electrico == 1;

            Auto auto = new Auto(placa, horaEntrada, tarifa, esElectrico);

            total = auto.calcularCobro(horaSalida);

        } else {

            Motocicleta moto = new Motocicleta(placa, horaEntrada, tarifa);

            total = moto.calcularCobro(horaSalida);
        }

        JOptionPane.showMessageDialog(null,
                "Total a pagar: $" + total);
    }
}