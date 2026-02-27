//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Pessoa p1 = new Pessoa( "Maria", 35, "Visitante");
        portaria(p1);

        Aluno a1 = new Aluno ( "Gabriel", 23, "TADS");
        blackboard(a1, 10);
        portaria(p1);

        Professor prof1 = new Professor("Ludovica", 33, 7000, 8);
        portaria(prof1);
        rh(prof1);

        Coordenador c1 = new Coordenador("Rogério",35,10000,8, "TADS");
        portaria(c1);
        rh(c1);
    }

    public static void coordenacao(Coordenador c){
        c.fazReuniao();
    }

    public static void portaria(Pessoa p){
        p.passaCatraca();
    }

    public static void blackboard(Aluno a, int nota){
        a.fazAvaliacao(nota);
    }

    public static void rh(Professor p ){
        p.recebeSalario();
    }
}