package com.guilherme.operadoracartao.card.application.port.out;

import com.guilherme.operadoracartao.card.domain.ClientDomain;

import java.util.Optional;


public interface IClientRepositoryOUT {

    ClientDomain save(ClientDomain clienteDomain);

    Boolean findByEmail(String email);

    Optional<ClientDomain> findByCPF(String cpf);
}
