public class ContaFormatter {
    private final Conta conta;

    public ContaFormatter(Conta conta) {
        this.conta = conta;
    }

    public String formatar() {
        StringBuilder extrato = new StringBuilder();
        for (Operacao operacao : conta.getOperacoes()) {
            extrato.append(operacao).append("\n");
        }

        return "-----CLIENTE-----\n" +
                conta.getCliente() +
                "\n\n" +
                "-----CONTA-----\n" +
                conta.getAgencia().formatarResumo(conta.getNumeroConta(), conta.getSaldo()) +
                "\n\n" +
                "-----EXTRATO-----\n" +
                extrato +
                "\n";
    }
}

