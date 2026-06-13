package relatorio;

import modelo.TrechoRodovia;
import iot.MonitoravelViaIoT;
import intervencao.RocadaMecanizada;
import intervencao.RocadaManual;
import intervencao.Pulverizacao;

public class GeradorRelatorio {

    public void gerarRelatorio(TrechoRodovia[] trechos) {
        System.out.println("========================================");
        System.out.println("   RELATÓRIO DE PRIORIDADE DE ROÇADA   ");
        System.out.println("========================================");

        for (TrechoRodovia trecho : trechos) {

            // Atualiza sensor IoT se o trecho tiver a tecnologia
            if (trecho instanceof MonitoravelViaIoT) {
                ((MonitoravelViaIoT) trecho).transmitirDadosSensor();
            }

            System.out.println("----------------------------------------");
            System.out.println("Trecho: KM " + trecho.getKmInicial() + " até KM " + trecho.getKmFinal());
            System.out.println("Tipo: " + trecho.getTipo());
            System.out.printf("Altura da vegetação: %.2f m%n", trecho.getAlturaVegetacao());

            if (trecho.precisaRocada()) {
                if (trecho.getAlturaVegetacao() >= 0.8) {
                    System.out.println("PRIORIDADE ALTA - Roçada Mecanizada necessária!");
                    RocadaMecanizada rocada = new RocadaMecanizada("Equipe A", "Urgente", "Trator");
                    rocada.executarServico();
                } else if (trecho.getAlturaVegetacao() >= 0.6) {
                    System.out.println("PRIORIDADE MÉDIA - Roçada Manual necessária!");
                    RocadaManual manual = new RocadaManual("Equipe C", "Esta semana", "Roçadeira costal");
                    manual.executarServico();
                } else {
                    System.out.println("PRIORIDADE BAIXA - Pulverização necessária!");
                    Pulverizacao pulv = new Pulverizacao("Equipe B", "Este mês", "Herbicida");
                    pulv.executarServico();
                }
            } else {
                System.out.println("OK - Sem necessidade de intervenção.");
            }
        }

        System.out.println("========================================");
        System.out.println("         FIM DO RELATÓRIO               ");
        System.out.println("========================================");
    }
}