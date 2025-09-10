public class CartaPais {
    // Atributos básicos da carta
    private String codigo;
    private String nomeCidade;
    private String estado;
    private long populacao;
    private double pib; // em bilhões
    private double area; // em km²
    private int pontosTuristicos;
    
    // Atributos calculados
    private double densidadePopulacional;
    private double pibPerCapita;
    
    // Construtor
    public CartaPais(String codigo, String nomeCidade, String estado, 
                     long populacao, double pib, double area, int pontosTuristicos) {
        this.codigo = codigo;
        this.nomeCidade = nomeCidade;
        this.estado = estado;
        this.populacao = populacao;
        this.pib = pib;
        this.area = area;
        this.pontosTuristicos = pontosTuristicos;
        
        // Calcula automaticamente os valores derivados
        calcularValoresDerivados();
    }
    
    // Método para calcular densidade populacional e PIB per capita
    private void calcularValoresDerivados() {
        this.densidadePopulacional = this.populacao / this.area;
        this.pibPerCapita = (this.pib * 1000000000) / this.populacao;
    }
    
    // Getters
    public String getCodigo() { return codigo; }
    public String getNomeCidade() { return nomeCidade; }
    public String getEstado() { return estado; }
    public long getPopulacao() { return populacao; }
    public double getPib() { return pib; }
    public double getArea() { return area; }
    public int getPontosTuristicos() { return pontosTuristicos; }
    public double getDensidadePopulacional() { return densidadePopulacional; }
    public double getPibPerCapita() { return pibPerCapita; }
    
    // Método para exibir a carta formatada
    public void exibirCarta() {
        System.out.println("================================");
        System.out.println("CÓDIGO: " + codigo);
        System.out.println("CIDADE: " + nomeCidade);
        System.out.println("ESTADO: " + estado);
        System.out.println("================================");
        System.out.printf("POPULAÇÃO: %,d habitantes%n", populacao);
        System.out.printf("PIB: R$ %.2f bilhões%n", pib);
        System.out.printf("ÁREA: %.2f km²%n", area);
        System.out.println("PONTOS TURÍSTICOS: " + pontosTuristicos);
        System.out.printf("DENSIDADE POP.: %.2f hab/km²%n", densidadePopulacional);
        System.out.printf("PIB PER CAPITA: R$ %.2f%n", pibPerCapita);
        System.out.println("================================");
    }
}
