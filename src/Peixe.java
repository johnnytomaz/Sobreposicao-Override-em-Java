public class Peixe extends Animal {

    private String corEscama;

    public void soltarBolha(){
        System.out.println("O peixe está soltando bolhas!");
    }

    @Override
    public void locomover() {
        System.out.println("O peixe está nadando!");
    }

    @Override
    public void alimentar() {
        System.out.println("O peixe está comendo!");
    }

    @Override
    public void emitirSom() {
        System.out.println("O peixe não faz som!");
    }

    public String getCorEscama() {
        return corEscama;
    }

    public void setCorEscama(String corEscama) {
        this.corEscama = corEscama;
    }
}
