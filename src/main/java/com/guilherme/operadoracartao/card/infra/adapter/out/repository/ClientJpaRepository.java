package com.guilherme.operadoracartao.card.infra.adapter.out.repository;

import com.guilherme.operadoracartao.card.infra.adapter.out.entity.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClientJpaRepository extends JpaRepository<ClientEntity, Long> {

    boolean existsByEmail(String email);

    Optional<ClientEntity> findByCpf(String cpf);
}
