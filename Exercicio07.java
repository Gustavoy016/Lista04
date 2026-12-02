package lista04;

public class Exercicio07 {
    public static void main(String[] args) {
        Livro livro = new Livro();
        livro.titulo = "Dom Casmurro";
        livro.emprestar();
        System.out.println(livro.titulo + " disponível: " + livro.disponivel);
        livro.devolver();
        System.out.println(livro.titulo + " disponível: " + livro.disponivel);
    }

    static class Livro {
        String titulo;
        boolean disponivel = true;

        void emprestar() {
            disponivel = false;
        }

        void devolver() {
            disponivel = true;
        }
    }
}
