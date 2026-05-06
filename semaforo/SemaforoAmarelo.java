package semaforo;

public class SemaforoAmarelo extends SemaforoEstado {

    private SemaforoAmarelo() {}
    private static SemaforoAmarelo instance = new SemaforoAmarelo();
    public static SemaforoAmarelo getInstance() { return instance; }

    public String getEstado() { return "Amarelo"; }

    public boolean parar(Semaforo semaforo) {
        semaforo.setEstado(SemaforoVermelho.getInstance());
        return true;
    }

    public boolean avancar(Semaforo semaforo) {
        semaforo.setEstado(SemaforoVerde.getInstance());
        return true;
    }
}