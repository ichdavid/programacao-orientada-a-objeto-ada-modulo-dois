package SegundaAulaLoja.domain;

public class Brinquedo {

    //atributos
    private String nomeBrinquedo;
    private int quantidadeEstoque;
    private double precoBrinquedo;
    private String codigoBarras;

    //construtor - metodo especial que vai dizer como o objeto pode ser construido

    public Brinquedo(String nomeBrinquedo, int quantidadeEstoque, double precoBrinquedo){
        this.nomeBrinquedo = nomeBrinquedo;
        this.quantidadeEstoque = quantidadeEstoque;
        this.precoBrinquedo = precoBrinquedo;
        this.codigoBarras = "123456";
    }

    public Brinquedo(String nomeBrinquedo, int quantidadeEstoque, double precoBrinquedo, String codigoBarras){
        this.nomeBrinquedo = nomeBrinquedo;
        this.quantidadeEstoque = quantidadeEstoque;
        this.precoBrinquedo = precoBrinquedo;
        this.codigoBarras = codigoBarras;
    }

    public Brinquedo(String nomeBrinquedo) {
        this.nomeBrinquedo = nomeBrinquedo;
    }

    public Brinquedo(){}

    //caracteristicas e comportamentos
    public void mostrarInformacoes(){
        System.out.println("Nome: " + nomeBrinquedo);
        System.out.println("Preço do brinquedo: " + precoBrinquedo);
        System.out.println("Codigo de barras: " + codigoBarras);
    }

    public void setNomeBrinquedo(String nomeBrinquedo){
        this.nomeBrinquedo = nomeBrinquedo;
    }

    public String getNomeBrinquedo(){
        return nomeBrinquedo;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public double getPrecoBrinquedo() {
        return precoBrinquedo;
    }

    public void setPrecoBrinquedo(double precoBrinquedo) {
        this.precoBrinquedo = precoBrinquedo;
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    @Override
    public String toString() {
        return "Brinquedo{" +
                "nomeBrinquedo='" + nomeBrinquedo + '\'' +
                ", quantidadeEstoque=" + quantidadeEstoque +
                ", precoBrinquedo=" + precoBrinquedo +
                ", codigoBarras='" + codigoBarras + '\'' +
                '}';
    }
}
