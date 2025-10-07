class Turma {
    private String codigo;
    private Professor professor;
    
    public Turma(String codigo) {
        this.codigo = codigo;
        this.professor = null; 
    }
    
    public Turma(String codigo, Professor professor) {
        this.codigo = codigo;
        this.professor = professor;
    }
    
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Professor getProfessor() {
        return professor;
    }
    
    public void setProfessor(Professor p) {
        this.professor = p;
        System.out.println("Professor " + p.getNome() + " associado à turma " + codigo);
    }
   
    public void removerProfessor() {
        if (professor != null) {
            System.out.println("Professor " + professor.getNome() + " removido da turma " + codigo);
            this.professor = null;
        } else {
            System.out.println("Turma " + codigo + " não possui professor associado.");
        }
    }

    public void resumo() {
        System.out.println("=== RESUMO DA TURMA ===");
        System.out.println("Código da Turma: " + codigo);
        if (professor != null) {
            System.out.println("Professor: " + professor.getNome());
        } else {
            System.out.println("Professor: Não atribuído");
        }
        System.out.println("=======================");
    }

    public void infoCompleta() {
        System.out.println("\n INFORMAÇÕES DA TURMA ");
        System.out.println("Código: " + codigo);
        if (professor != null) {
            System.out.println("Professor responsável: " + professor.getNome());
        } else {
            System.out.println(" Turma sem professor atribuído");
        }
    }
}