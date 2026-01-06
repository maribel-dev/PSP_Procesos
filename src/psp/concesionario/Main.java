package psp.concesionario;

public class Main {

    public static void main(String[] args) {

        ControlVehiculos control = new ControlVehiculos();

        // Crear y arrancar 9 clientes (hilos)
        for (int i = 1; i <= 9; i++) {
            Cliente c = new Cliente(i, control);
            c.start();
        }
    }
}
