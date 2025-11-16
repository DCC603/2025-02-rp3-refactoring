public class Agencia {
    private final int numero;
    private final String gerente;

    public Agencia(int numero, String gerente) {
        this.numero = numero;
        this.gerente = gerente;
    }

    public int getNumero() {
        return numero;
    }

    public String getGerente() {
        return gerente;
    }

    public String formatarResumo(int numeroConta, double saldo) {
        return String.format("Ag.: %d\nConta: %d\nGerente: %s\nSaldo: %.2f", numero, numeroConta, gerente, saldo);
    }
}

