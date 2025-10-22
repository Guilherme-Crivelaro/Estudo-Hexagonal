package com.guilherme.operadoracartao.card.infra.adapter.out.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Entity
@Table
@AllArgsConstructor
@NoArgsConstructor
public class CardEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String number;
    private LocalDate expirationDate;
    private String cvv;
    private double limit;
    private double availableLimit;
    private LocalDate lastLimitChange;
    private Integer invoiceDueDate;

    @OneToOne
    @JoinColumn(name = "client_id")
    private ClientEntity client;

    public CardEntity(String numeroCartao, LocalDate dataExpiracao, String cvv, double limiteCredito,
                      ClientEntity cliente, LocalDate ultimaAlteracaoLimite, Integer dataVencimentoFatura) {
    }
}
