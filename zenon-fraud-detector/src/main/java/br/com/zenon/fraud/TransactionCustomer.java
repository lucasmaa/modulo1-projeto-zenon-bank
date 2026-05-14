package br.com.zenon.fraud;

import java.math.BigDecimal;

//Nomes e salfo de uma conta
public record TransactionCustomer(String nome, BigDecimal saldoAntigo,
                                  BigDecimal saldoNovo) {




}
