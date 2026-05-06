package semaforo;

public class SemaforoVerde extends SemaforoEstado {

    private SemaforoVerde() {}
    private static SemaforoVerde instance = new SemaforoVerde();
    public static SemaforoVerde getInstance() { return instance; }

    public String getEstado() { return "Verde"; }

    public boolean aguardar(Semaforo semaforo) {
        semaforo.setEstado(SemaforoAmarelo.getInstance());
        return true;
    }

    public boolean parar(Semaforo semaforo) {
        semaforo.setEstado(SemaforoVermelho.getInstance());
        return true;
    }
}