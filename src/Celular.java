public class Celular extends DispositivoDeMidia
{

    private String musicaAtual;
    private String arista;

    public Celular (String nome, String musica, String arista) {
        super(nome);
        this.musicaAtual = musica;
        this.arista = arista;
    }

    @Override
    public void reproduzir() {
        System.out.println("O " + this.nomeDoDispositivo + " está tocando a música: '" + this.musicaAtual + " 'de " + this.arista + ".");
    }
}
