public class ContaBancaria {

    private String titular;
    private double saldo;
    private double limiteSaque;

    // Getters
    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getLimiteSaque() {
        return limiteSaque;
    }

    // Setters
    public void setTitular(String titular) {
        if (titular == null || titular.isEmpty()) {
            System.out.println("Nome inválido");
        } else {
            this.titular = titular;
        }
    }

    public void setLimiteSaque(double limiteSaque) {
        if (limiteSaque <= 0) {
            System.out.println("Limite inválido");
        } else {
            this.limiteSaque = limiteSaque;
        }
    }

    // Métodos
    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de depósito inválido");
        } else {
            saldo = saldo + valor;
        }
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido");
        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente");
        } else if (valor > limiteSaque) {
            System.out.println("Limite de saque excedido");
        } else {
            saldo = saldo - valor;
            System.out.println("Saque realizado com sucesso");
        }
    }

    // Desafio extra
    public void exibirDados() {
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldo);
        System.out.println("Limite de saque: " + limiteSaque);
    }
}