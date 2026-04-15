package factory.model;

public class Arqueiro implements Personagem {

    @Override
    public void atacar() {
        System.out.println("factory.model.Arqueiro usa rajada de flechas!");
    }

    @Override
    public void defender() {
        System.out.println("factory.model.Arqueiro usa evasao!");
    }
}
