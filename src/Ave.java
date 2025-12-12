public class Ave extends Animal{

    private String corPena;

    public void fazerNinho(){
        System.out.println("A ave está montando um ninho!");
    }

    @Override
    public void locomover() {
        System.out.println("A ave está voando!");
    }

    @Override
    public void alimentar() {
        System.out.println("A ave está se alimentando!");
    }

    @Override
    public void emitirSom() {
        System.out.println("A ave está cantando!");
    }

    public String getCorPena() {
        return corPena;
    }

    public void setCorPena(String corPena) {
        this.corPena = corPena;
    }
}
