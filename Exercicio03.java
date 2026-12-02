package lista04;

public class Exercicio03 {
    public static void main(String[] args) {
        Retangulo figura = new Retangulo();
        figura.largura = 4;
        figura.altura = 3;
        System.out.println(figura.area());
    }

    static class Retangulo {
        double largura;
        double altura;

        double area() {
            return largura * altura;
        }
    }
}
