import model.Personagem;

public class Mago implements Personagem {

    @Override
    public void atacar() {
        System.out.println("Mago usa bola de fogo!");
    }

    @Override
    public void defender() {
        System.out.println("Mago usa escudo magico!");
    }
}
