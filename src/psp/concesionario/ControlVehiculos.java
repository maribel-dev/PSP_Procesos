package psp.concesionario;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Semaphore;

public class ControlVehiculos {

    // Semáforo con 4 permisos y fairness (cola justa)
    private final Semaphore semaforo = new Semaphore(4, true);

    // Pool de vehículos reales (1..4)
    private final ArrayBlockingQueue<Integer> vehiculos =
            new ArrayBlockingQueue<>(4);

    // Constructor: cargamos los vehículos disponibles
    public ControlVehiculos() {
        for (int i = 1; i <= 4; i++) {
            vehiculos.add(i);
        }
    }

    // Entrada: bloquea si no hay plazas
    public int entrar(int idCliente) {
        try {
            System.out.println("Cliente " + idCliente + " quiere ENTRAR...");
            semaforo.acquire();              // pide permiso
            int vehiculo = vehiculos.take(); // asigna vehículo real
            System.out.println("✅ Cliente " + idCliente +
                    " ENTRA con vehículo " + vehiculo +
                    ". Plazas libres: " + semaforo.availablePermits());
            return vehiculo;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("⚠️ Cliente " + idCliente + " fue interrumpido.");
            return -1;
        }
    }

    // Salida: libera vehículo y permiso
    public void salir(int idCliente, int vehiculo) {
        try {
            vehiculos.put(vehiculo);   // devuelve el vehículo
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            semaforo.release();        // libera plaza SIEMPRE
            System.out.println("🚗 Cliente " + idCliente +
                    " SALE del vehículo " + vehiculo +
                    ". Plazas libres: " + semaforo.availablePermits());
        }
    }
}
