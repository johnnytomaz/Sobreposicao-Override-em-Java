public class Reptil extends Animal {

    private String corEscama;

    @Override
    public void locomover() {
        System.out.println("O reptil está rastejando!");
    }

    @Override
    public void alimentar() {
        System.out.println("O reptil está comendo!");

    }

    @Override
    public void emitirSom() {
        System.out.println("O reptil está fazendo barulho!");

    }

    public String getCorEscama() {
        return corEscama;
    }

    public void setCorEscama(String corEscama) {
        this.corEscama = corEscama;
    }
}
