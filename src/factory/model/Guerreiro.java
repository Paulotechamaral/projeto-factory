package factory.model;

public class Guerreiro implements Personagem {

    @Override
    public void atacar() {
        System.out.println("factory.model.Guerreiro usa golpe poderoso!");
    }

    @Override
    public void defender() {
        System.out.println("factory.model.Guerreiro usa muralha de escudos!");
    }
}
