package caja;

import cliente.Cliente;

import java.util.LinkedList;
import java.util.Queue;

public class Caja {
    private Queue<Cliente> colaClientes;
    private int tiempoRestanteAtencion;
    private int clienteAtendidos;
    private int tiempoTotalEspera;

    public Caja(){
        colaClientes = new LinkedList<>();
        tiempoRestanteAtencion =0;
        clienteAtendidos = 0;
        tiempoTotalEspera = 0;
    }

    public Queue<Cliente> getColaClientes() {
        return colaClientes;
    }

    public int getClienteAtendidos() {
        return clienteAtendidos;
    }

    public int getTiempoTotalEspera() {
        return tiempoTotalEspera;
    }

    public void atenderCliente(int minutoActual){
        if(tiempoRestanteAtencion > 0){
            tiempoRestanteAtencion--;
        }
        if(tiempoRestanteAtencion == 0 && !colaClientes.isEmpty()){
            Cliente cliente = colaClientes.poll();
            clienteAtendidos++;

            int espera = minutoActual - cliente.getTiempoLlegada();
            tiempoTotalEspera = tiempoTotalEspera + espera;
            tiempoRestanteAtencion = cliente.getTiempAtencion();
        }
    }

    public void agregarClienteAlaCola(Cliente cliente){
        colaClientes.add(cliente);
    }
    public int obtenerTamanioCola(){
         return colaClientes.size();
    }
}
