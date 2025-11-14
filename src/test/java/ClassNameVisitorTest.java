import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ClassNameVisitorTest {

    @Test
    void deveExibirAluno() {
        Aluno aluno = new Aluno(1, "Ana", new Curso("Sistemas de Informação"));

        ClassNameVisitor visitor = new ClassNameVisitor();
        assertEquals("Aluno", visitor.exibir(aluno));
    }

    @Test
    void deveExibirProfessor() {
        Professor professor = new Professor(1, "Maria", "Doutorado");

        ClassNameVisitor visitor = new ClassNameVisitor();
        assertEquals("Professor", visitor.exibir(professor));
    }

    @Test
    void deveExibirFuncionario() {
        Funcionario funcionario = new Funcionario(1, "Pedro", 5000.0f);

        ClassNameVisitor visitor = new ClassNameVisitor();
        assertEquals("Funcionario", visitor.exibir(funcionario));
    }

}