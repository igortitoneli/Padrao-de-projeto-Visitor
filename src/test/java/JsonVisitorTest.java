import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JsonVisitorTest {

    @Test
    void deveExibirAluno() {
        Aluno aluno = new Aluno(1, "Ana", new Curso("Sistemas de Informação"));

        JsonVisitor visitor = new JsonVisitor();
        assertEquals("{" +
            "\tmatricula: " + aluno.getMatricula() + "," +
            "\tnome: '" + aluno.getNome() + ',' +
            "\tcurso: " + aluno.getNomeCurso() +
        '}', visitor.exibir(aluno));
    }

    @Test
    void deveExibirProfessor() {
        Professor professor = new Professor(1, "Maria", "Doutorado");

        JsonVisitor visitor = new JsonVisitor();
        assertEquals("{" +
            "\tmatricula: " + professor.getMatricula() + "," +
            "\tnome: " + professor.getNome() + ',' +
            "\ttitulacao: " + professor.getTitulacao() +
        '}', visitor.exibir(professor));
    }

    @Test
    void deveExibirFuncionario() {
        Funcionario funcionario = new Funcionario(1, "Pedro", 5000.0f);

        JsonVisitor visitor = new JsonVisitor();
        assertEquals("Funcionario{" +
            "\tcodigo: " + funcionario.getCodigo() + "," +
            "\tnome: '" + funcionario.getNome() + ',' +
            "\tsalario: " + funcionario.getSalario() +
        '}', visitor.exibir(funcionario));
    }

}