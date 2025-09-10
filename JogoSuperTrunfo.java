import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class JogoSuperTrunfo {
    private ArrayList<CartaPais> baralho;
    private ArrayList<CartaPais> cartasJogador1;
    private ArrayList<CartaPais> cartasJogador2;
    private Scanner scanner;
    
    public JogoSuperTrunfo(ArrayList<CartaPais> cartas) {
        this.baralho = new ArrayList<>(cartas);
        this.cartasJogador1 = new ArrayList<>();
        this.cartasJogador2 = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }
    
    // Distribui as cartas entre os jogadores
    public void distribuirCartas() {
        Collections.shuffle(baralho);
        
        for (int i = 0; i < baralho.size(); i++) {
            if (i % 2 == 0) {
                cartasJogador1.add(baralho.get(i));
            } else {
                cartasJogador2.add(baralho.get(i));
            }
        }
        
        System.out.println("🎴 Cartas distribuídas!");
        System.out.println("Jogador 1: " + cartasJogador1.size() + " cartas");
        System.out.println("Jogador 2: " + cartasJogador2.size() + " cartas");
    }
    
    // Joga uma rodada
    public void jogarRodada() {
        if (cartasJogador1.isEmpty() || cartasJogador2.isEmpty()) {
            System.out.println("🏁 Jogo finalizado!");
            return;
        }
        
        CartaPais cartaJ1 = cartasJogador1.get(0);
        CartaPais cartaJ2 = cartasJogador2.get(0);
        
        System.out.println("\n=== NOVA RODADA ===");
        System.out.println("\n🎯 Carta do Jogador 1:");
        cartaJ1.exibirCarta();
        
        System.out.println("\n🎯 Carta do Jogador 2:");
        cartaJ2.exibirCarta();
        
        // Jogador 1 escolhe o atributo
        int atributoEscolhido = escolherAtributo();
        
        double valorJ1 = obterValorAtributo(cartaJ1, atributoEscolhido);
        double valorJ2 = obterValorAtributo(cartaJ2, atributoEscolhido);
        
        String nomeAtributo = obterNomeAtributo(atributoEscolhido);
        
        System.out.printf("\n⚔️ COMPARAÇÃO - %s:%n", nomeAtributo);
        System.out.printf("Jogador 1: %.2f%n", valorJ1);
        System.out.printf("Jogador 2: %.2f%n", valorJ2);
        
        // Determina o vencedor
        if (valorJ1 > valorJ2) {
            System.out.println("\n🏆 Jogador 1 VENCEU!");
            CartaPais cartaVencedora = cartasJogador1.remove(0);
            CartaPais cartaPerdedora = cartasJogador2.remove(0);
            cartasJogador1.add(cartaVencedora);
            cartasJogador1.add(cartaPerdedora);
        } else if (valorJ2 > valorJ1) {
            System.out.println("\n🏆 Jogador 2 VENCEU!");
            CartaPais cartaVencedora = cartasJogador2.remove(0);
            CartaPais cartaPerdedora = cartasJogador1.remove(0);
            cartasJogador2.add(cartaVencedora);
            cartasJogador2.add(cartaPerdedora);
        } else {
            System.out.println("\n🤝 EMPATE! Cartas voltam para o final dos baralhos.");
            cartasJogador1.add(cartasJogador1.remove(0));
            cartasJogador2.add(cartasJogador2.remove(0));
        }
        
        System.out.println("\n📊 Placar atual:");
        System.out.println("Jogador 1: " + cartasJogador1.size() + " cartas");
        System.out.println("Jogador 2: " + cartasJogador2.size() + " cartas");
    }
    
    // Menu para escolher atributo
    private int escolherAtributo() {
        System.out.println("\n🎯 Escolha o atributo para comparar:");
        System.out.println("1 - População");
        System.out.println("2 - PIB");
        System.out.println("3 - Área");
        System.out.println("4 - Pontos Turísticos");
        System.out.println("5 - Densidade Populacional");
        System.out.println("6 - PIB per Capita");
        
        System.out.print("Sua escolha (1-6): ");
        int escolha = scanner.nextInt();
        
        while (escolha < 1 || escolha > 6) {
            System.out.print("Opção inválida! Digite entre 1-6: ");
            escolha = scanner.nextInt();
        }
        
        return escolha;
    }
    
    // Obtém o valor do atributo escolhido
    private double obterValorAtributo(CartaPais carta, int atributo) {
        switch (atributo) {
            case 1: return carta.getPopulacao();
            case 2: return carta.getPib();
            case 3: return carta.getArea();
            case 4: return carta.getPontosTuristicos();
            case 5: return carta.getDensidadePopulacional();
            case 6: return carta.getPibPerCapita();
            default: return 0;
        }
    }
    
    // Obtém o nome do atributo
    private String obterNomeAtributo(int atributo) {
        switch (atributo) {
            case 1: return "População";
            case 2: return "PIB";
            case 3: return "Área";
            case 4: return "Pontos Turísticos";
            case 5: return "Densidade Populacional";
            case 6: return "PIB per Capita";
            default: return "Desconhecido";
        }
    }
    
    // Verifica se o jogo terminou
    public boolean jogoTerminado() {
        return cartasJogador1.isEmpty() || cartasJogador2.isEmpty();
    }
    
    // Anuncia o vencedor final
    public void anunciarVencedor() {
        if (cartasJogador1.isEmpty()) {
            System.out.println("\n🎉 JOGADOR 2 É O CAMPEÃO! 🎉");
        } else if (cartasJogador2.isEmpty()) {
            System.out.println("\n🎉 JOGADOR 1 É O CAMPEÃO! 🎉");
        }
    }
}
