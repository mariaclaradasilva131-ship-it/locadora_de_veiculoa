
public class CarroEletrico extends Carro implements Eletrico {

    private int nivelBateria;


    @Override
    public void carregarBateria() {
        this.nivelBateria = 100;
    }

    public int getNivelBateria() {
        return nivelBateria;
    }

    public void setNivelBateria(int nivelBateria) {
        this.nivelBateria = nivelBateria;
    }
}