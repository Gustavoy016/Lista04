package lista04;

public class Exercicio01 {
    public static void main(String[] args) {
        Pessoa ana = new Pessoa("Ana", 20);
        Pessoa bruno = new Pessoa("Bruno", 22);
        ana.exibir();
        bruno.exibir();
    }

    static class Pessoa {
        String nome;
        int idade;

        Pessoa(String nome, int idade) {
            this.nome = nome;
            this.idade = idade;
        }

        void exibir() {
            System.out.println(nome + ", " + idade + " anos");
        }
    }
}
