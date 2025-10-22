package com.guilherme.operadoracartao.card.infra.adapter.in.dto.response;

public record ClientResponseDTO(String name,
                                String email,
                                Integer age,
                                String cpf,
                                CardResponseDTO card) {
}
