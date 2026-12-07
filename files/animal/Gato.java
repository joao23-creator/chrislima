package animal;

public class Gato extends Animal implements Domesticavel{

    public void Gato(String nome, int anoNascimento){
        super(nome, anoNascimento);
    }

    @Override
    public void emitirSom(){
        System.out.println("Maiu, Miau, Miau, charrkkkk!");
    }

    @Override
    public void brincar();

}
