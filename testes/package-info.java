package semaforo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SemaforoTeste {

    @Test
    void deveIniciarNoEstadoVermelho() {
        Semaforo semaforo = new Semaforo();
        assertEquals("Vermelho", semaforo.getNomeEstado());
    }

    @Test
    void deveAvancarDeVermelhoParaVerde() {
        Semaforo semaforo = new Semaforo();
        assertTrue(semaforo.avancar());
        assertEquals("Verde", semaforo.getNomeEstado());
    }

    @Test
    void naoDeveAguardarNoVermelho() {
        Semaforo semaforo = new Semaforo();
        assertFalse(semaforo.aguardar());
    }

    @Test
    void naoDevePararNoVermelho() {
        Semaforo semaforo = new Semaforo();
        assertFalse(semaforo.parar());
    }

    @Test
    void deveAguardarDeVerdeParaAmarelo() {
        Semaforo semaforo = new Semaforo();
        semaforo.avancar();
        assertTrue(semaforo.aguardar());
        assertEquals("Amarelo", semaforo.getNomeEstado());
    }

    @Test
    void devePararDeVerdeParaVermelho() {
        Semaforo semaforo = new Semaforo();
        semaforo.avancar();
        assertTrue(semaforo.parar());
        assertEquals("Vermelho", semaforo.getNomeEstado());
    }

    @Test
    void devePararDeAmareloParaVermelho() {
        Semaforo semaforo = new Semaforo();
        semaforo.avancar();
        semaforo.aguardar();
        assertTrue(semaforo.parar());
        assertEquals("Vermelho", semaforo.getNomeEstado());
    }

    @Test
    void deveAvancarDeAmareloParaVerde() {
        Semaforo semaforo = new Semaforo();
        semaforo.avancar();
        semaforo.aguardar();
        assertTrue(semaforo.avancar());
        assertEquals("Verde", semaforo.getNomeEstado());
    }

    @Test
    void naoDeveAguardarNoAmarelo() {
        Semaforo semaforo = new Semaforo();
        semaforo.avancar();
        semaforo.aguardar();
        assertFalse(semaforo.aguardar());
    }
}