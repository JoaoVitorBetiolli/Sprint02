package main;

import modelo.TrechoRodovia;
import modelo.TrechoUmido;
import modelo.TrechoSeco;
import relatorio.GeradorRelatorio;

public class Main {

    public static void main(String[] args) {

        TrechoRodovia[] trechos = new TrechoRodovia[5];

        trechos[0] = new TrechoUmido(0, 10, 0.3);
        trechos[1] = new TrechoSeco(10, 20, 0.2);
        trechos[2] = new TrechoUmido(20, 30, 0.9);
        trechos[3] = new TrechoSeco(30, 40, 0.6);
        trechos[4] = new TrechoUmido(40, 50, 0.1);

        // Simula crescimento da vegetação
        for (TrechoRodovia trecho : trechos) {
            trecho.crescerVegetacao();
        }

        // Gera o relatório de prioridade
        GeradorRelatorio relatorio = new GeradorRelatorio();
        relatorio.gerarRelatorio(trechos);
    }
}