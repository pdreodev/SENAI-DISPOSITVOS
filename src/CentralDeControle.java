public class CentralDeControle
{
    public void apertarPlay(DispositivoDeMidia dispositivo) {
        System.out.println("Conectando ao dispositivo: " + dispositivo.nomeDoDispositivo);
        dispositivo.reproduzir();
        System.out.println("---");
    }
    public static void main(String[] args) {
        CentralDeControle controle = new CentralDeControle();

        SmartTV tvDaSala = new SmartTV("TV da Sala", "Matrix");
        Celular meuCelular = new Celular("iphone", "Stairway to Heaven", "Led Zeppelin");
        RadioAuto radioDoCarro = new RadioAuto("Rádio do Carro", 98.9);

    }
}
