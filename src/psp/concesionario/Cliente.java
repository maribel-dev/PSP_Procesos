
package psp.concesionario;

public class Cliente extends Thread {

    private final int idCliente;
    private final ControlVehiculos control;

    public Cliente(int idCliente, ControlVehiculos control) {
        super("Cliente-" + idCliente); // nombre del hilo (para logs)
        this.idCliente = idCliente;
        this.control = control;
    }

    @Override
    public void run() {
        int vehiculo = control.entrar(idCliente);
        if (vehiculo == -1) return; // si fue interrumpido, salimos

        try {
            // Simula que el cliente usa el vehículo un rato
            Thread.sleep(1000 + (int) (Math.random() * 2000));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            control.salir(idCliente, vehiculo);
        }
    }
}
