public class JsonVisitor implements Visitor {

    public String exibir(Pessoa pessoa) {
        return pessoa.aceitar(this);
    }

    @Override
    public String exibirAluno(Aluno aluno) {
        return "{" +
            "\tmatricula: " + aluno.getMatricula() + "," +
            "\tnome: '" + aluno.getNome() + ',' +
            "\tcurso: " + aluno.getNomeCurso() +
        '}';
    }

    @Override
    public String exibirProfessor(Professor professor) {
        return "{" +
            "\tmatricula: " + professor.getMatricula() + "," +
            "\tnome: " + professor.getNome() + ',' +
            "\ttitulacao: " + professor.getTitulacao() +
        '}';
    }

    @Override
    public String exibirFuncionario(Funcionario funcionario) {
        return "Funcionario{" +
            "\tcodigo: " + funcionario.getCodigo() + "," +
            "\tnome: '" + funcionario.getNome() + ',' +
            "\tsalario: " + funcionario.getSalario() +
        '}';
    }
}
