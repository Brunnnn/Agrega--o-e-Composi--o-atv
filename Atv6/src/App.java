public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("=== DEMONSTRAÇÃO DE AGREGAÇÃO ===\n");
        
        System.out.println("1. CRIANDO PROFESSORES:");
        Professor professor1 = new Professor("Dr. Carlos Silva");
        Professor professor2 = new Professor("Dra. Ana Santos");
        Professor professor3 = new Professor("Prof. João Oliveira");
        
        professor1.exibirInfo();
        professor2.exibirInfo();
        professor3.exibirInfo();

        System.out.println("\n2. CRIANDO TURMAS:");
        Turma turmaMatematica = new Turma("MAT2024-01");
        Turma turmaPortugues = new Turma("POR2024-01", professor2); 
        
        System.out.println("Turma de Matemática criada: " + turmaMatematica.getCodigo());
        System.out.println("Turma de Português criada: " + turmaPortugues.getCodigo());
        
        System.out.println("\n3. RESUMO DAS TURMAS (ANTES DA ASSOCIAÇÃO):");
        turmaMatematica.resumo();
        turmaPortugues.resumo();

        System.out.println("\n4. ASSOCIANDO PROFESSOR À TURMA DE MATEMÁTICA:");
        turmaMatematica.setProfessor(professor1);
        

        System.out.println("\n5. RESUMO APÓS PRIMEIRA ASSOCIAÇÃO:");
        turmaMatematica.resumo();
        turmaPortugues.resumo();
        
 
        System.out.println("\n6. TROCANDO O PROFESSOR DA TURMA DE MATEMÁTICA:");
        turmaMatematica.setProfessor(professor3);
        

        System.out.println("\n7. RESUMO APÓS A TROCA:");
        turmaMatematica.resumo();
        turmaPortugues.resumo();
     
        System.out.println("\n8. REMOVENDO PROFESSOR DA TURMA DE PORTUGUÊS:");
        turmaPortugues.removerProfessor();
        turmaPortugues.resumo();
        

        System.out.println("\n9. TENTANDO REMOVER PROFESSOR DE TURMA SEM PROFESSOR:");
        turmaPortugues.removerProfessor();
 
        System.out.println("\n10. SITUAÇÃO FINAL:");
        turmaMatematica.infoCompleta();
        turmaPortugues.infoCompleta();
        
     
        System.out.println("\n11. DEMONSTRAÇÃO DA INDEPENDÊNCIA DOS OBJETOS:");
        System.out.println("Professor 1 ainda existe: " + professor1.getNome());
        System.out.println("Professor 2 ainda existe: " + professor2.getNome());
        System.out.println("Professor 3 ainda existe: " + professor3.getNome());
        
        System.out.println("\n=== FIM DA DEMONSTRAÇÃO ===");
    }
}