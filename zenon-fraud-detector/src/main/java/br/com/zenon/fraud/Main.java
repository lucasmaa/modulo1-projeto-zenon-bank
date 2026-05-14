package br.com.zenon.fraud;


import java.util.List;

public class Main {
    public static void main(String[] args) {

        TransactionIngestor ingestor = new TransactionIngestor();
        String  caminhoOrigem = "data/PS_20174392719_1491204439457_log.csv";


        List<Transaction> potecheio = ingestor.importarTransacoes(caminhoOrigem);
        for (int i = 0; i < 10; i++){
            System.out.println(potecheio.get(i));
        }
    }
}

