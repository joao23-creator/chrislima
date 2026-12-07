package animal;

public class Cachorro extends Animal implements Domesticavel{

    public void Cachorro(String nome, int anoNascimento){
        super (nome, anoNascimento);
    }

    @Override
    public void emitirSom(){
        System.out.println("Au, Au, wolf, wolf!");
    }

    @Override
    public void brincar();
}
