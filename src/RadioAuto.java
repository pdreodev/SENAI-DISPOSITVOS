public class RadioAuto extends DispositivoDeMidia{

    private double estacaoAtualFM;

    public  RadioAuto(String nome, double estacao){
        super(nome);
        this.estacaoAtualFM = estacao;
    }
    @Override
    public void reproduzir() {
        System.out.println("O " + this.nomeDoDispositivo + " está sintonizado na estação de rádio FM " + this.estacaoAtualFM + ".");
    }
}
