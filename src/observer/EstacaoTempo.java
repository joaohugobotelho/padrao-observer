package observer;

import java.util.ArrayList;
import java.util.List;

public class EstacaoTempo implements Subject {

    private List<Observer> observers = new ArrayList<>();
    private float temperatura;

    @Override
    public void adicionarObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void removerObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notificarObserver() {
        for (Observer o : observers) {
            o.atualizar(temperatura);
        }
    }

    public void setTemperatura(float temperatura) {
        this.temperatura = temperatura;
        notificarObserver();
    }
}