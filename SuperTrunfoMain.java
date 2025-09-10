import java.util.Scanner;

public class SuperTrunfoMain {
    private static SistemaCadastroCartas sistema;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        sistema = new SistemaCadastroCartas();
        scanner = new Scanner(System.in);
        
        // Cadastra algumas cartas iniciais para teste
        cadastrarCartasIniciais();
        
        int opcao;
        do {
            exibirMenu();
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer
            
            switch (opcao) {
                case 1:
                    sistema.cadastrarCarta();
                    break;
                case 2:
                    sistema.listarCartas();
                    break;
                case 3:
                    iniciarJogo();
                    break;
                case 0:
                    System.out.println("👋 Obrigado por jogar Super Trunfo!");
                    break;
                default:
                    System.out.println("❌ Opção inválida!");
            }
        } while (opcao != 0);
        
        scanner.close();
    }
    
    private static void exibirMenu() {
        System.out.println("\n🎮 === SUPER TRUNFO DE PAÍSES ===");
        System.out.println("1 - Cadastrar nova carta");
        System.out.println("2 - Listar cartas cadastradas");
        System.out.println("3 - Iniciar jogo");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }
    
    private static void iniciarJogo() {
        if (sistema.getCartas().size() < 2) {
            System.out.println("❌ É necessário pelo menos 2 cartas para jogar!");
            return;
        }
        
        JogoSuperTrunfo jogo = new JogoSuperTrunfo(sistema.getCartas());
        jogo.distribuirCartas();
        
        System.out.println("\n🎮 Iniciando o jogo!");
        System.out.println("Pressione ENTER para cada rodada...");
        
        while (!jogo.jogoTerminado()) {
            scanner.nextLine(); // Espera o jogador pressionar ENTER
            jogo.jogarRodada();
        }
        
        jogo.anunciarVencedor();
    }
    
    // Método para cadastrar cartas iniciais
    private static void cadastrarCartasIniciais() {
        // São Paulo
        sistema.getCartas().add(new CartaPais("A01", "São Paulo", "SP", 
                                             12396372, 869.6, 1521.11, 150));
        
        // Rio de Janeiro  
        sistema.getCartas().add(new CartaPais("A02", "Rio de Janeiro", "RJ", 
                                             6775561, 354.9, 1200.28, 200));
        
        // Brasília
        sistema.getCartas().add(new CartaPais("A03", "Brasília", "DF", 
                                             3094325, 254.8, 5760.78, 80));
        
        // Salvador
        sistema.getCartas().add(new CartaPais("A04", "Salvador", "BA", 
                                             2872347, 92.4, 692.82, 120));
        
        System.out.println("✅ Cartas iniciais cadastradas automaticamente!");
    }
}
