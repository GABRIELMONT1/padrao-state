package semaforo;

public class SemaforoVermelho extends SemaforoEstado {

    private SemaforoVermelho() {}
    private static SemaforoVermelho instance = new SemaforoVermelho();
    public static SemaforoVermelho getInstance() { return instance; }

    public String getEstado() { return "Vermelho"; }

    public boolean avancar(Semaforo semaforo) {
        semaforo.setEstado(SemaforoVerde.getInstance());
        return true;
    }
}