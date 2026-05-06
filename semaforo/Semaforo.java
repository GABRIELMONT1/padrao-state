package semaforo;

public class Semaforo {

    private SemaforoEstado estado;

    public Semaforo() {
        this.estado = SemaforoVermelho.getInstance();
    }

    public void setEstado(SemaforoEstado estado) { this.estado = estado; }
    public boolean avancar() { return estado.avancar(this); }
    public boolean aguardar() { return estado.aguardar(this); }
    public boolean parar() { return estado.parar(this); }
    public String getNomeEstado() { return estado.getEstado(); }
    public SemaforoEstado getEstado() { return estado; }
}