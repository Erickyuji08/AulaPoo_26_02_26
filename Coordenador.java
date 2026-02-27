public class Coordenador extends Professor {

    private String curso;

    public Coordenador(String nome, int idade, int salario, int cargaHoraria, String curso) {
        super(nome, idade, salario, cargaHoraria);
        this.curso = curso;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void fazReuniao(){
        System.out.println(
                this.getFuncao() + " " + getNome() +
                        "Chama reunião do curso de " + this .curso
        );
    }
}
