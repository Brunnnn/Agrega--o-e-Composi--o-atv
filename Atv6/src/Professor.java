class Professor {
    private String nome;
    
    public Professor(String nome) {
        this.nome = nome;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public void exibirInfo() {
        System.out.println("Professor: " + nome);
    }
}
