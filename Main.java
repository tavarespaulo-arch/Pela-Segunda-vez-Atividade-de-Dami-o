import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class Main {

    public static boolean cpfExiste(ArrayList<Usuario> lista, String cpf) {

        for (Usuario u : lista) {

            if (u.getCpf().equals(cpf)) {
                return true;
            }
        }

        return false;
    }

    public static boolean matriculaExiste(ArrayList<Usuario> lista, String matricula) {

        for (Usuario u : lista) {

            if (u instanceof Aluno) {

                Aluno a = (Aluno) u;

                if (a.getMatricula().equals(matricula)) {
                    return true;
                }
            }
        }

        return false;
    }

    public static boolean siapeExiste(ArrayList<Usuario> lista, String siape) {

        for (Usuario u : lista) {

            if (u instanceof Professor) {

                Professor p = (Professor) u;

                if (p.getSiape().equals(siape)) {
                    return true;
                }
            }
        }

        return false;
    }

    public static boolean dataValida(Date data) {

        Date hoje = new Date();

        int ano = data.getYear() + 1900;
        int anoAtual = hoje.getYear() + 1900;

        return ano >= 1920 && ano <= anoAtual;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        ArrayList<Usuario> lista = new ArrayList<>();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);

        int op;

        do {

            System.out.println("\nInforme uma opção:");
            System.out.println("1 - Cadastrar Usuário");
            System.out.println("2 - Editar Usuário");
            System.out.println("3 - Listar Usuários");
            System.out.println("4 - Remover Usuário");
            System.out.println("5 - Sair");

            op = teclado.nextInt();
            teclado.nextLine();

            switch (op) {

                case 1:

                    System.out.println("1 - Aluno");
                    System.out.println("2 - Professor");
                    System.out.print("Escolha o tipo: ");

                    int tipo = teclado.nextInt();
                    teclado.nextLine();

                    System.out.print("Nome: ");
                    String nome = teclado.nextLine();

                    System.out.print("CPF: ");
                    String cpf = teclado.nextLine();

                    if (cpfExiste(lista, cpf)) {

                        System.out.println("Erro: já existe um usuário com esse CPF!");
                        break;
                    }

                    Date dataN;

                    try {

                        System.out.print("Data de nascimento (dd/MM/yyyy): ");
                        dataN = sdf.parse(teclado.nextLine());

                        if (!dataValida(dataN)) {

                            System.out.println("Erro: data de nascimento inválida!");
                            break;
                        }

                    } catch (ParseException e) {

                        System.out.println("Data inválida!");
                        break;
                    }

                    if (tipo == 1) {

                        System.out.print("Matrícula: ");
                        String matricula = teclado.nextLine();

                        if (matriculaExiste(lista, matricula)) {

                            System.out.println("Erro: matrícula já cadastrada!");
                            break;
                        }

                        System.out.print("CRE: ");
                        double cre = teclado.nextDouble();
                        teclado.nextLine();

                        if (cre < 0 || cre > 100) {

                            System.out.println("Erro: o CRE deve estar entre 0 e 100!");
                            break;
                        }

                        lista.add(new Aluno(nome, cpf, dataN, matricula, cre));

                    } else if (tipo == 2) {

                        System.out.print("SIAPE: ");
                        String siape = teclado.nextLine();

                        if (siapeExiste(lista, siape)) {

                            System.out.println("Erro: SIAPE já cadastrado!");
                            break;
                        }

                        System.out.print("Carga Horária: ");
                        int cargaHoraria = teclado.nextInt();
                        teclado.nextLine();

                        lista.add(new Professor(nome, cpf, dataN, siape, cargaHoraria));

                    } else {

                        System.out.println("Tipo inválido!");
                        break;
                    }

                    System.out.println("Usuário cadastrado com sucesso!");
                    break;

                case 2:

                    if (lista.isEmpty()) {

                        System.out.println("Lista vazia!");
                        break;
                    }

                    for (int i = 0; i < lista.size(); i++) {

                        System.out.println(i + " - " + lista.get(i).getNome());
                    }

                    System.out.print("Escolha o índice: ");
                    int idxEdit = teclado.nextInt();
                    teclado.nextLine();

                    if (idxEdit >= 0 && idxEdit < lista.size()) {

                        Usuario u = lista.get(idxEdit);

                        System.out.print("Novo nome: ");
                        u.setNome(teclado.nextLine());

                        System.out.print("Novo CPF: ");
                        String novoCpf = teclado.nextLine();

                        boolean cpfDuplicado = false;

                        for (Usuario usuario : lista) {

                            if (usuario != u && usuario.getCpf().equals(novoCpf)) {

                                cpfDuplicado = true;
                                break;
                            }
                        }

                        if (cpfDuplicado) {

                            System.out.println("Erro: CPF já cadastrado!");
                            break;

                        } else {

                            u.setCpf(novoCpf);
                        }

                        try {

                            System.out.print("Nova data (dd/MM/yyyy): ");
                            Date novaData = sdf.parse(teclado.nextLine());

                            if (!dataValida(novaData)) {

                                System.out.println("Erro: data de nascimento inválida!");
                                break;
                            }

                            u.setDataNascimento(novaData);

                        } catch (ParseException e) {

                            System.out.println("Data inválida!");
                            break;
                        }

                        if (u instanceof Aluno) {

                            Aluno a = (Aluno) u;

                            System.out.print("Nova matrícula: ");
                            String novaMatricula = teclado.nextLine();

                            boolean matriculaDuplicada = false;

                            for (Usuario usuario : lista) {

                                if (usuario instanceof Aluno && usuario != a) {

                                    Aluno aluno = (Aluno) usuario;

                                    if (aluno.getMatricula().equals(novaMatricula)) {

                                        matriculaDuplicada = true;
                                        break;
                                    }
                                }
                            }

                            if (matriculaDuplicada) {

                                System.out.println("Erro: matrícula já cadastrada!");
                                break;
                            }

                            a.setMatricula(novaMatricula);

                            System.out.print("Novo CRE: ");
                            double novoCre = teclado.nextDouble();
                            teclado.nextLine();

                            if (novoCre < 0 || novoCre > 100) {

                                System.out.println("Erro: o CRE deve estar entre 0 e 100!");
                                break;
                            }

                            a.setCre(novoCre);

                        } else if (u instanceof Professor) {

                            Professor p = (Professor) u;

                            System.out.print("Novo SIAPE: ");
                            String novoSiape = teclado.nextLine();

                            boolean siapeDuplicado = false;

                            for (Usuario usuario : lista) {

                                if (usuario instanceof Professor && usuario != p) {

                                    Professor prof = (Professor) usuario;

                                    if (prof.getSiape().equals(novoSiape)) {

                                        siapeDuplicado = true;
                                        break;
                                    }
                                }
                            }

                            if (siapeDuplicado) {

                                System.out.println("Erro: SIAPE já cadastrado!");
                                break;
                            }

                            p.setSiape(novoSiape);

                            System.out.print("Nova carga horária: ");
                            p.setCargaHoraria(teclado.nextInt());
                            teclado.nextLine();
                        }

                        System.out.println("Atualizado com sucesso!");

                    } else {

                        System.out.println("Índice inválido!");
                    }

                    break;

                case 3:

                    if (lista.isEmpty()) {

                        System.out.println("Nenhum usuário cadastrado.");

                    } else {

                        for (int i = 0; i < lista.size(); i++) {

                            System.out.println("\nÍndice: " + i);
                            lista.get(i).exibir();
                        }
                    }

                    break;

                case 4:

                    if (lista.isEmpty()) {

                        System.out.println("Lista vazia!");
                        break;
                    }

                    for (int i = 0; i < lista.size(); i++) {

                        System.out.println(i + " - " + lista.get(i).getNome());
                    }

                    System.out.print("Escolha o índice: ");
                    int idxRem = teclado.nextInt();
                    teclado.nextLine();

                    if (idxRem >= 0 && idxRem < lista.size()) {

                        lista.remove(idxRem);
                        System.out.println("Removido com sucesso!");

                    } else {

                        System.out.println("Índice inválido!");
                    }

                    break;

                case 5:

                    System.out.println("Encerrando...");
                    break;

                default:

                    System.out.println("Opção inválida!");
            }

        } while (op != 5);

        teclado.close();
    }
}