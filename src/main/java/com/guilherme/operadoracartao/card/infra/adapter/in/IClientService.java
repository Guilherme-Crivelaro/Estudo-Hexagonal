package com.guilherme.operadoracartao.card.infra.adapter.in;

import com.guilherme.operadoracartao.card.domain.ClientDomain;

public interface IClientService {

    ClientDomain solicitarCartao(ClientDomain cliente);

    ClientDomain findByCpf(String cpf);
}
