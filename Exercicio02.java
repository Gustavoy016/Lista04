package lista04;

public class Exercicio02 {
    public static void main(String[] args) {
        Produto arroz = new Produto("Arroz", 25);
        Produto leite = new Produto("Leite", 6);
        Produto cafe = new Produto("Café", 32);
        Produto maior = arroz;
        if (leite.preco > maior.preco) {
            maior = leite;
        }
        if (cafe.preco > maior.preco) {
            maior = cafe;
        }
        System.out.println(maior.nome + ": R$ " + maior.preco);
    }

    static class Produto {
        String nome;
        double preco;

        Produto(String nome, double preco) {
            this.nome = nome;
            this.preco = preco;
        }
    }
}
