import model.Personagem;

public class Arqueiro implements Personagem {

    @Override
    public void atacar() {
        System.out.println("Arqueiro usa rajada de flechas!");
    }

    @Override
    public void defender() {
        System.out.println("Arqueiro usa evasao!");
    }
}
