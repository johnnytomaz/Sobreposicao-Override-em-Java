public class Mamifero extends Animal {

    private String corPelo;

    @Override
    public void locomover() {
        System.out.println("O mamifero está correndo!");
    }

    @Override
    public void alimentar() {
        System.out.println("O mamifero está comendo!");
    }

    @Override
    public void emitirSom() {
        System.out.println("O mamifero está fazendo barulho!");
    }

    public String getCorPelo() {
        return corPelo;
    }

    public void setCorPelo(String corPelo) {
        this.corPelo = corPelo;
    }


}
