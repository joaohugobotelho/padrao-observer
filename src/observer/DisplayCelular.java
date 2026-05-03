package observer;

public class DisplayCelular implements Observer{
    
    private float temperatura;

    @Override
    public void atualizar( float temperatura ) {
        this.temperatura = temperatura;
    }

    public float getTemperatura() {
        return temperatura;
    }
}
