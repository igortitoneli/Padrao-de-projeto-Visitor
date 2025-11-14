public class ClassNameVisitor implements Visitor {

    public String exibir(Pessoa pessoa) {
        return pessoa.aceitar(this);
    }

    @Override
    public String exibirAluno(Aluno aluno) {
        return "Aluno";
    }

    @Override
    public String exibirProfessor(Professor professor) {
        return "Professor";
    }

    @Override
    public String exibirFuncionario(Funcionario funcionario) {
        return "Funcionario";
    }
}
