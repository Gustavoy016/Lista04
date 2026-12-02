package lista04;

public class Exercicio05 {
    public static void main(String[] args) {
        Lampada lampada = new Lampada();
        lampada.ligar();
        System.out.println(lampada.ligada);
        lampada.desligar();
        System.out.println(lampada.ligada);
    }

    static class Lampada {
        boolean ligada;

        void ligar() {
            ligada = true;
        }

        void desligar() {
            ligada = false;
        }
    }
}
