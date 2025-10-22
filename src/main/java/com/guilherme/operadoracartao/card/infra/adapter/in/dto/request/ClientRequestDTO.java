package com.guilherme.operadoracartao.card.infra.adapter.in.dto.request;

public record ClientRequestDTO (String name,
                                String email,
                                Integer age,
                                String cpf,
                                AddressRequestDTO address,
                                double incomeMonthly,
                                String InvoiceDueDate) {
}
