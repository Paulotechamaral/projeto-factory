package factory.model;

public class Mago implements Personagem {

    @Override
    public void atacar() {
        System.out.println("factory.model.Mago usa bola de fogo!");
    }

    @Override
    public void defender() {
        System.out.println("factory.model.Mago usa escudo magico!");
    }
}
