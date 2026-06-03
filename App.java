import java.util.ArrayList;
import java.util.List;

public class App {

    public static void main(String[] args) {

        List<ContaBancaria> contas = new ArrayList<>();
        ContaBancaria conta1 = new ContaBancaria();
        conta1.setTitular("Ana Lima");
        conta1.setLimiteSaque(1500);
        conta1.depositar(3000);
        conta1.sacar(500);      
        conta1.sacar(-100);   
        conta1.sacar(2000);      
        conta1.sacar(1600);     
        contas.add(conta1);

        ContaBancaria conta2 = new ContaBancaria();
        conta2.setTitular("Carlos Souza");
        conta2.setLimiteSaque(800);
        conta2.depositar(1200);
        conta2.depositar(-50);   
        conta2.sacar(700);     
        conta2.sacar(600);     
        contas.add(conta2);

        ContaBancaria conta3 = new ContaBancaria();
        conta3.setTitular("");            
        conta3.setTitular(null);          
        conta3.setTitular("Maria Oliveira");
        conta3.setLimiteSaque(-100);     
        conta3.setLimiteSaque(2000);
        conta3.depositar(5000);
        conta3.sacar(1500);    
        conta3.sacar(4000);     
        contas.add(conta3);

        System.out.println("\n=== DADOS DAS CONTAS ===");
        for (ContaBancaria conta : contas) {
            conta.exibirDados();
   
        }
    }
}
