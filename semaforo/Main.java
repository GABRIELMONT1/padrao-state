package semaforo;

public class Main {
    public static void main(String[] args) {

        Semaforo semaforo = new Semaforo();
        System.out.println("Estado: " + semaforo.getNomeEstado());

        semaforo.avancar();
        System.out.println("Após avancar: " + semaforo.getNomeEstado());

        semaforo.aguardar();
        System.out.println("Após aguardar: " + semaforo.getNomeEstado());

        semaforo.parar();
        System.out.println("Após parar: " + semaforo.getNomeEstado());
    }
}