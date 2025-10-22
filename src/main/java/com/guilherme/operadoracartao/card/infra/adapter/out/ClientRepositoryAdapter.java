package com.guilherme.operadoracartao.card.infra.adapter.out;

import com.guilherme.operadoracartao.card.application.port.out.IClientRepositoryOUT;
import com.guilherme.operadoracartao.card.domain.ClientDomain;
import com.guilherme.operadoracartao.card.infra.adapter.in.mapper.ClientMapper;
import com.guilherme.operadoracartao.card.infra.adapter.out.entity.ClientEntity;
import com.guilherme.operadoracartao.card.infra.adapter.out.repository.ClientJpaRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ClientRepositoryAdapter implements IClientRepositoryOUT {

    private final ClientJpaRepository clientJpaRepository;
    private final ClientMapper clientMapper;

    @Override
    @Transactional
    public ClientDomain save(ClientDomain clientDomain) {
        ClientEntity entity = clientMapper.toEntity(clientDomain);
        ClientEntity saved = clientJpaRepository.save(entity);
        return clientMapper.toDomain(saved);
    }

    @Override
    public Boolean findByEmail(String email) {
        return clientJpaRepository.existsByEmail(email);
    }

    @Override
    public Optional<ClientDomain> findByCPF(String cpf) {
        return clientJpaRepository.findByCpf(cpf).map(clientMapper::toDomain);
    }
}
