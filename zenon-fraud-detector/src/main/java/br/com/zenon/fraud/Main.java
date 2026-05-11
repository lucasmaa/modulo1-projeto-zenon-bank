package br.com.zenon.fraud;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Transaction transaction = new Transaction(
                1,
                TransactionType.PAYMENT,
                new BigDecimal("9839.64"),
                new AccountState("C1231006815", new BigDecimal("170136.00"), new BigDecimal("160296.36")),
                new AccountState("M1979787155", new BigDecimal("0.00"), new BigDecimal("0.00")),
                false,
                false
        );
        System.out.println(transaction);
        System.out.println();

        Transaction transaction2 = new Transaction(
                743,
                TransactionType.CASH_OUT,
                new BigDecimal("850002.52"),
                new AccountState("C1280323807", new BigDecimal("850002.52"), new BigDecimal("0.0")),
                new AccountState("C873221189", new BigDecimal("6510099.11"), new BigDecimal("7360101.63")),
                true,
                false
        );
        System.out.println(transaction2);
    }
}

