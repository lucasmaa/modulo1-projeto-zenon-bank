package br.com.zenon.fraud;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class TransactionIngestor {
    public List<Transaction> importarTransacoes (String caminhoArquivo){

        List<Transaction> transacoes = new ArrayList<>();

        try {

            FileReader buscador = new FileReader(caminhoArquivo);
            BufferedReader pulmao = new BufferedReader(buscador);

            //Não ler a priemira linha
            pulmao.readLine();
            int contador = 0;
            String linha = pulmao.readLine();

            while (linha != null && contador <1000){

                String[] pedacos = linha.split(",");

                //A Tradução da Genética (As Conversões)
                int step = Integer.parseInt(pedacos[0]);
                TransactionType tipo = TransactionType.valueOf(pedacos[1]);
                BigDecimal valor = new BigDecimal(pedacos[2]);
                boolean isFraude = pedacos[9].equals("1");
                boolean isFlaggedFraude = pedacos[10].equals("1");

                TransactionCustomer clienteOrigem = new TransactionCustomer(
                        pedacos[3],
                        new BigDecimal(pedacos[4]),
                        new BigDecimal(pedacos[5])
                );

                TransactionCustomer clienteDestino = new TransactionCustomer(
                        pedacos[6],
                        new BigDecimal(pedacos[7]),
                        new BigDecimal(pedacos[8])
                );

                Transaction novaTransacao = new Transaction(step, tipo, valor, clienteOrigem, clienteDestino, isFraude, isFlaggedFraude);
                transacoes.add(novaTransacao);


                contador++;
                linha = pulmao.readLine();

            }

        } catch (IOException e){
            System.out.println("Erro leitura: " + e.getMessage());
        }

        return transacoes;
    }
}
