package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import observer.DisplayCelular;
import observer.DisplayPainel;
import observer.EstacaoTempo;

public class ObserverTest {

    @Test
    public void deveNotificarObservers() {
        EstacaoTempo estacao = new EstacaoTempo();

        DisplayCelular celular = new DisplayCelular();
        DisplayPainel painel = new DisplayPainel();

        estacao.adicionarObserver(celular);
        estacao.adicionarObserver(painel);

        estacao.setTemperatura(30.0f);

        assertEquals(30.0f, celular.getTemperatura(), 0.001f);
        assertEquals(30.0f, painel.getTemperatura(), 0.001f);
    }

    @Test
    public void naoDeveNotificarObserverRemovido() {
        EstacaoTempo estacao = new EstacaoTempo();

        DisplayCelular celular = new DisplayCelular();

        estacao.adicionarObserver(celular);
        estacao.removerObserver(celular);

        estacao.setTemperatura(20.0f);

        assertEquals(0.0f, celular.getTemperatura(), 0.001f);
    }
}