package lista04;

public class Exercicio09 {
    public static void main(String[] args) {
        Celular celular = new Celular("Samsung", "Galaxy");
        System.out.println(celular.marca + " " + celular.modelo);
    }

    static class Celular {
        String marca;
        String modelo;

        Celular(String marca, String modelo) {
            this.marca = marca;
            this.modelo = modelo;
        }
    }
}
