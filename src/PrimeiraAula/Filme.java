package PrimeiraAula;

 class Filme {
    //carcteristicas e comportamentos

    //atributos (caracteristicas)
    private String nome;
    private int duracao;
    private String diretor;
    private int nota;
    private String genero;

    //construtor -> não tem retorno e é o mesmo nome da classe
    Filme(){}

     Filme (String nome ){
        this.nome = nome;
    }


    //comportamento -> metodos da classe

     //metodos get e setter

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

     public int getDuracao() {
         return duracao;
     }

     public void setDuracao(int duracao) {
         this.duracao = duracao;
     }

     public String getDiretor() {
         return diretor;
     }

     public void setDiretor(String diretor) {
         this.diretor = diretor;
     }

     public int getNota() {
         return nota;
     }

     public void setNota(int nota) {
         this.nota = nota;
     }

     public String getGenero() {
         return genero;
     }

     public void setGenero(String genero) {
         this.genero = genero;
     }

     @Override
     public String toString() {
         return "Filme{" +
                 "nome='" + nome + '\'' +
                 ", duracao=" + duracao +
                 ", diretor='" + diretor + '\'' +
                 ", nota=" + nota +
                 ", genero='" + genero + '\'' +
                 '}';
     }
 }
