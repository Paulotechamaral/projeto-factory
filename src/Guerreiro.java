import model.Personagem;

public class Guerreiro implements Personagem {

    @Override
    public void atacar() {
        System.out.println("Guerreiro usa golpe poderoso!");
    }

    @Override
    public void defender() {
        System.out.println("Guerreiro usa muralha de escudos!");
    }
}
