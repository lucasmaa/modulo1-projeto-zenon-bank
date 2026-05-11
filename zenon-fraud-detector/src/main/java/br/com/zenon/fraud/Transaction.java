package br.com.zenon.fraud;

import java.math.BigDecimal;

//Ingredientes da transação
public record Transaction(int step, TransactionType type, BigDecimal amount, AccountState origin, AccountState destination, boolean isFraud, boolean isFlaggedFraud) {
}

