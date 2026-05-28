
import java.util.Date;

public class Aluno extends Usuario {

    private String matricula;
    private double cre;

    public Aluno(String nome, String cpf, Date dataNascimento, String matricula, double cre)  {
        super(nome, cpf, dataNascimento);
        this.matricula = matricula;
        this.cre = cre;
    }

    @Override
    public void exibir() {
        super.exibir();
        System.out.println("Matríclua: " + matricula);
        System.out.println("CRE: " + cre);
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public double getCre() {
        return cre;
    }

    public void setCre(double cre) {
        this.cre = cre;
    }


}
