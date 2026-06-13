package intervencao;

public abstract class IntervencaoOperacional {

    private String responsavel;
    private String dataAgendamento;

    public IntervencaoOperacional(String responsavel, String dataAgendamento) {
        this.responsavel = responsavel;
        this.dataAgendamento = dataAgendamento;
    }

    public abstract void executarServico();

    public void exibirDetalhes() {
        System.out.println("Responsável: " + responsavel);
        System.out.println("Data agendada: " + dataAgendamento);
    }

    public String getResponsavel() { return responsavel; }
    public String getDataAgendamento() { return dataAgendamento; }
}