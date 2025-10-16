package objetiva2;

public class Execute {
    public static void main(String[] args) {
        Professor p1 = new Professor("Samara");
        Turma t1 = new Turma("POO");

        t1.setProfessor(p1);
        t1.resumo();

        Professor p2 = new Professor("Felipe");
        t1.setProfessor(p2);
        t1.resumo();
    }
}
