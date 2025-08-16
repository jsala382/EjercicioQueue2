package simulacionSupermercado;

import caja.Caja;
import cliente.Cliente;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Random;

public class SimulacionSupermercado {
    private List<Caja> cajas;
    private int clientesQueSeFueron;
    private Random random;

    public SimulacionSupermercado() {
        cajas = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            cajas.add(new Caja());
        }
        clientesQueSeFueron = 0;
        random = new Random();
    }

    public void ejecutarSimulacion() {
        int tiempoSimulacion = 600;
        int proximaLlegada = getTiempoLlegada();
        for (int minuto = 0; minuto < tiempoSimulacion; minuto++) {
            for (Caja caja : cajas) {
                caja.atenderCliente(minuto);
            }
            if (minuto == proximaLlegada) {
                Cliente nuevocliente = new Cliente(minuto, getTiempoAtencion());
                PriorityQueue<Caja> prioridad = new PriorityQueue<>(
                        (c1, c2) -> Integer.compare(c1.obtenerTamanioCola(), c2.obtenerTamanioCola())
                );
                prioridad.addAll(cajas);
                Caja mejorCaja = prioridad.poll();
                if (mejorCaja.obtenerTamanioCola() < 6) {
                    mejorCaja.agregarClienteAlaCola(nuevocliente);
                } else {
                    clientesQueSeFueron++;
                }
                proximaLlegada = minuto + getTiempoLlegada();
            }
        }
    }


    public void mostrarResultado(){
        for(int i=0 ; i < cajas.size(); i++){
            Caja caja = cajas.get(i);
            System.out.println("La caja " + (i+1) + " atendio a " + caja.getClienteAtendidos()+ " clientes");
            System.out.printf("Tiempo en promedio de la cola: %.2finutos%n",
                                ((caja.getClienteAtendidos() > 0)?
                                        (caja.getTiempoTotalEspera()/(double)caja.getClienteAtendidos()) : 0)  );
        }
        System.out.println("Clientes que se fueron "+ clientesQueSeFueron);
    }

    public int getTiempoLlegada() {
        return random.nextInt(2) + 2;
    }

    public int getTiempoAtencion() {
        return random.nextInt(7) + 5;
    }


}
