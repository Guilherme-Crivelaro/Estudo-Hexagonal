package com.guilherme.operadoracartao.card.infra.adapter.in.dto.response;

public record CardResponseDTO(String number,
                              String expirationDate,
                              String cvv,
                              double limit) {
}
