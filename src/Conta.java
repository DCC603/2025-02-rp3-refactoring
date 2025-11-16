import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Conta {
    private final Cliente cliente;
    private final Agencia agencia;
    private final int numeroConta;
    private double saldo;
    private final List<Operacao> operacoes;

    public Conta(String nomeCliente, String cpfCliente, String telefoneCliente, int numAgencia, int numConta, String gerente, double saldo) {
        this(new Cliente(nomeCliente, cpfCliente, telefoneCliente), new Agencia(numAgencia, gerente), numConta, saldo);
    }

    public Conta(Cliente cliente, Agencia agencia, int numeroConta, double saldo) {
        this.cliente = cliente;
        this.agencia = agencia;
        this.numeroConta = numeroConta;
        this.saldo = saldo;
        this.operacoes = new ArrayList<>();
    }

    public Conta(Cliente cliente, Agencia agencia, int numeroConta) {
        this(cliente, agencia, numeroConta, 0);
    }

    public Conta() {
        this(new Cliente(null, null, null), new Agencia(0, null), 0, 0);
    }

    public void depositar(double valor) {
        executarOperacao(TipoOperacao.DEPOSITO, valor);
    }

    public void sacar(double valor) {
        executarOperacao(TipoOperacao.SAQUE, valor);
    }

    public void realizarOperacao(char tipo, double valor) {
        realizarOperacao(TipoOperacao.fromCodigo(tipo), valor);
    }

    public void realizarOperacao(TipoOperacao tipo, double valor) {
        executarOperacao(tipo, valor);
    }

    private void executarOperacao(TipoOperacao tipo, double valor) {
        aplicarSaldo(tipo, valor);
        registrarOperacao(tipo, valor);
    }

    private void aplicarSaldo(TipoOperacao tipo, double valor) {
        if (tipo == TipoOperacao.DEPOSITO) {
            saldo += valor;
        } else if (tipo == TipoOperacao.SAQUE) {
            saldo -= valor;
        }
    }

    private void registrarOperacao(TipoOperacao tipo, double valor) {
        operacoes.add(new Operacao(tipo, valor));
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Agencia getAgencia() {
        return agencia;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public List<Operacao> getOperacoes() {
        return Collections.unmodifiableList(operacoes);
    }

    @Override
    public String toString() {
        return new ContaFormatter(this).formatar();
    }
}
