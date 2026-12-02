package lista04;

public class Exercicio06 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.nota1 = 7;
        aluno.nota2 = 9;
        System.out.println(aluno.calcularMedia());
    }

    static class Aluno {
        double nota1;
        double nota2;

        double calcularMedia() {
            return (nota1 + nota2) / 2;
        }
    }
}
