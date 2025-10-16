package objetiva2;

public class Turma {
    String codigo;
    Professor professor;

    Turma (String codigo) {
        this.codigo = codigo;
    }

    void setProfessor(Professor professor) {
        this.professor = professor;
    }

    void resumo() {
        System.out.println("Turma: " + codigo);
        if (professor != null) {
            System.out.println("Professor: " + professor.nome);
        } else {
            System.out.println("Professor: N/A");
        }
    }
}
