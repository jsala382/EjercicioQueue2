package cliente;

public class Cliente {
    private int tiempoLlegada;
    private int tiempAtencion;

    public Cliente (int tiempoLlegada, int tiempAtencion){
        this.tiempoLlegada = tiempoLlegada;
        this.tiempAtencion = tiempAtencion;
    }

    public int getTiempoLlegada() {
        return tiempoLlegada;
    }

    public int getTiempAtencion() {
        return tiempAtencion;
    }
}
