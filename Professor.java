
import java.util.Date;

public class Professor extends Usuario {
    private String siape;
    private int cargaHoraria;

    public Professor(String nome, String cpf, Date dataNascimento, String siape, int cargaHoraria) {
        super(nome, cpf, dataNascimento);
        this.siape = siape;
        this.cargaHoraria = cargaHoraria;
    }

    @Override
    public void exibir() {
        super.exibir();
        System.out.println("Siape: " + siape);
        System.out.println("Carga Horaria: " + cargaHoraria);
    }

    public String getSiape() {
        return siape;
    }

    public void setSiape(String siape) {
        this.siape = siape;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }
}  
