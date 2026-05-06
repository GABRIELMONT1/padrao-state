package semaforo;

public abstract class SemaforoEstado {

    public abstract String getEstado();

    public boolean avancar(Semaforo semaforo) { return false; }
    public boolean aguardar(Semaforo semaforo) { return false; }
    public boolean parar(Semaforo semaforo) { return false; }
}