import java.util.ArrayList;
import java.util.List;

public class App {

    public static void main(String[] args) {

        List<ContaBancaria> contas = new ArrayList<>();

        // Conta 1
        ContaBancaria conta1 = new ContaBancaria();
        conta1.setTitular("Ana Lima");
        conta1.setLimiteSaque(1500);
        conta1.depositar(3000);
        conta1.sacar(500);       // válido
        conta1.sacar(-100);      // valor inválido
        conta1.sacar(2000);      // saldo insuficiente
        conta1.sacar(1600);      // limite de saque excedido
        contas.add(conta1);

        // Conta 2
        ContaBancaria conta2 = new ContaBancaria();
        conta2.setTitular("Carlos Souza");
        conta2.setLimiteSaque(800);
        conta2.depositar(1200);
        conta2.depositar(-50);   // depósito inválido
        conta2.sacar(700);       // válido
        conta2.sacar(600);       // limite de saque excedido
        contas.add(conta2);

        // Conta 3
        ContaBancaria conta3 = new ContaBancaria();
        conta3.setTitular("");             // nome inválido
        conta3.setTitular(null);           // nome inválido
        conta3.setTitular("Maria Oliveira");
        conta3.setLimiteSaque(-100);       // limite inválido
        conta3.setLimiteSaque(2000);
        conta3.depositar(5000);
        conta3.sacar(1500);      // válido
        conta3.sacar(4000);      // saldo insuficiente
        contas.add(conta3);

        // Exibindo dados de todas as contas
        System.out.println("\n=== DADOS DAS CONTAS ===");
        for (ContaBancaria conta : contas) {
            conta.exibirDados();
            System.out.println("---");
        }
    }
}