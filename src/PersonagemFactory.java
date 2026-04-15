import model.Personagem;

public class PersonagemFactory {

    public static Personagem criarPersonagem(String tipo){
        if (tipo.equalsIgnoreCase("guerreiro")){
            return new Guerreiro();
        }else if (tipo.equalsIgnoreCase("mago")){
            return new Mago();
        }else if (tipo.equalsIgnoreCase("arqueiro")){
            return new Arqueiro();
        }

        try {
            throw new IllegalAccessException("Tipo de personagem invalido!");
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
}
