package com.guilherme.operadoracartao.card.infra.adapter.out.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tb_client")
public class ClientEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    private Long id;

    private String name;
    private String email;
    private Integer age;
    private String cpf;
    private double incomeMonthly;

    @OneToOne(mappedBy = "client", cascade = CascadeType.ALL)
    private AddressEntity address;

    @OneToOne(mappedBy = "client", cascade = CascadeType.ALL)
    private CardEntity card;
}
