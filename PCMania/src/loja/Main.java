package loja;

import modelo.*;                //Puxa todas as classes da pasta modelo
import util.ProcessarPedido;    //Puxa a classe que n tem objetos
import java.util.Scanner;       // Scanner: classe padrão do Java para ler o teclado

public class Main {


    public static void main(String[] args) {

        //Pc 1{

            SistemaOperacional so1 = new SistemaOperacional("macOS Sequoia", 64);

            Computador pc1 = new Computador("Apple", 257.0f, so1);

            pc1.addHardware(new HardwareBasico("Processador Core i3", 2200f));
            pc1.addHardware(new HardwareBasico("Memoria RAM",          8f));
            pc1.addHardware(new HardwareBasico("HD",                   500f));

            // Adicionamos o acessório USB que acompanha o PC
            pc1.addMemoriaUSB(new MemoriaUSB("Pen-drive", 16)); // 16 Gb

        // fim-Pc 1

        //Pc 2{

        SistemaOperacional so2 = new SistemaOperacional("Windows 8", 64);
        Computador pc2 = new Computador("Samsung", 1491.0f, so2);
        pc2.addHardware(new HardwareBasico("Processador Core i5", 3370f)); // 3370 MHz
        pc2.addHardware(new HardwareBasico("Memoria RAM",          16f));  // 16 Gb
        pc2.addHardware(new HardwareBasico("HD",                   1024f));// 1 Tb = 1024 Gb
        pc2.addMemoriaUSB(new MemoriaUSB("Pen-drive", 32));                // 32 Gb

        // fim-Pc 2

        // Pc 3{

        SistemaOperacional so3 = new SistemaOperacional("Windows 10", 64);
        Computador pc3 = new Computador("Dell", 5935.0f, so3);
        pc3.addHardware(new HardwareBasico("Processador Core i7", 4500f)); // 4500 MHz
        pc3.addHardware(new HardwareBasico("Memoria RAM",          32f));  // 32 Gb
        pc3.addHardware(new HardwareBasico("HD",                   2048f));// 2 Tb = 2048 Gb
        pc3.addMemoriaUSB(new MemoriaUSB("HD Externo", 1024));             // 1 Tb

        // fim-Pc 3


        //Array dos computadores que podem ser escolhidos
        Computador[] promocoes = { pc1, pc2, pc3 };

        Cliente cliente = new Cliente("Jubs", "111.222.333-44");

        Scanner scanner = new Scanner(System.in);

        // Exibindo o menu de promoções para o usuario
        System.out.println("==========================================");
        System.out.println("        BEM-VINDO A PC MANIA!            ");
        System.out.println("==========================================");
        System.out.println("Promocoes disponiveis:");
        System.out.println();
        System.out.println("  [1] Apple    - R$ 257,00");
        System.out.println("      Core i3 2200MHz | RAM 8Gb | HD 500Gb | Pen-drive 16Gb");
        System.out.println();
        System.out.println("  [2] Samsung  - R$ 1.491,00");
        System.out.println("      Core i5 3370MHz | RAM 16Gb | HD 1Tb | Pen-drive 32Gb");
        System.out.println();
        System.out.println("  [3] Dell     - R$ 5.935,00");
        System.out.println("      Core i7 4500MHz | RAM 32Gb | HD 2Tb | HD Externo 1Tb");
        System.out.println();
        System.out.println("  [0] Finalizar compra");
        System.out.println("==========================================");

        int opcao; // variável local para guardar a opção digitada

        //While para as escolhas dos PCs

        do {
            System.out.print("Digite o codigo do PC desejado (0 para finalizar): ");
            opcao = scanner.nextInt();

            if (opcao >= 1 && opcao <= 3) {

                Computador pcEscolhido = promocoes[opcao - 1];  //Puxa o PC escolhido como objeto

                cliente.adicionarComputador(pcEscolhido);       //Adiciona o objeto para o cliente

                //SOUT para confirmar
                System.out.println("PC adicionado ao carrinho: " + pcEscolhido.getMarca() + " - R$ " + pcEscolhido.getPreco());
                System.out.println();

            } else if (opcao == 0) {
                System.out.println("Finalizando compra...");

            } else {
                // Qualquer outro número é inválido
                System.out.println("Opcao invalida! Digite 1, 2, 3 ou 0.");
            }

        } while (opcao != 0); // repete enquanto o usuário não digitar 0

        System.out.println();
        cliente.mostrarResumo();

        ProcessarPedido.enviarPedido(
            cliente.getComputadores(),    // o array de PCs comprados
            cliente.getQtdComputadores()  // quantos PCs foram comprados
        );

    }

}
