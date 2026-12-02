package lista04;

public class Exercicio08 {
    public static void main(String[] args) {
        Curso curso = new Curso("Java", 40);
        System.out.println(curso.nome + ": " + curso.cargaHoraria + " horas");
    }

    static class Curso {
        String nome;
        int cargaHoraria;

        Curso(String nome, int cargaHoraria) {
            this.nome = nome;
            this.cargaHoraria = cargaHoraria;
        }
    }
}
