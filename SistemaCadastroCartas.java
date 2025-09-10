import java.util.ArrayList;
import java.util.Scanner;

public class SistemaCadastroCartas {
    private ArrayList<CartaPais> cartas;
    private Scanner scanner;
    
    public SistemaCadastroCartas() {
        this.cartas = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }
    
    // Método para cadastrar uma nova carta
    public void cadastrarCarta() {
        System.out.println("\n=== CADASTRO DE NOVA CARTA ===");
        
        System.out.print("Digite o código da carta (ex: A01): ");
        String codigo = scanner.nextLine();
        
        System.out.print("Nome da cidade: ");
        String nomeCidade = scanner.nextLine();
        
        System.out.print("Estado: ");
        String estado = scanner.nextLine();
        
        System.out.print("População: ");
        long populacao = scanner.nextLong();
        
        System.out.print("PIB (em bilhões): ");
        double pib = scanner.nextDouble();
        
        System.out.print("Área (em km²): ");
        double area = scanner.nextDouble();
        
        System.out.print("Número de pontos turísticos: ");
        int pontosTuristicos = scanner.nextInt();
        scanner.nextLine(); // Limpa o buffer
        
        // Cria a carta e adiciona à lista
        CartaPais novaCarta = new CartaPais(codigo, nomeCidade, estado, 
                                           populacao, pib, area, pontosTuristicos);
        cartas.add(novaCarta);
        
        System.out.println("\n✅ Carta cadastrada com sucesso!");
        novaCarta.exibirCarta();
    }
    
    // Método para listar todas as cartas
    public void listarCartas() {
        if (cartas.isEmpty()) {
            System.out.println("\n❌ Nenhuma carta cadastrada ainda.");
            return;
        }
        
        System.out.println("\n=== CARTAS CADASTRADAS ===");
        for (int i = 0; i < cartas.size(); i++) {
            System.out.println("\nCarta " + (i + 1) + ":");
            cartas.get(i).exibirCarta();
        }
    }
    
    public ArrayList<CartaPais> getCartas() {
        return cartas;
    }
}
