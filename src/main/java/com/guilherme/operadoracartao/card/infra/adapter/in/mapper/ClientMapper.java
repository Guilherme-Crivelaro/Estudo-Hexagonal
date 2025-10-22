package com.guilherme.operadoracartao.card.infra.adapter.in.mapper;

import com.guilherme.operadoracartao.card.domain.CardDomain;
import com.guilherme.operadoracartao.card.domain.ClientDomain;
import com.guilherme.operadoracartao.card.infra.adapter.in.dto.request.ClientRequestDTO;
import com.guilherme.operadoracartao.card.infra.adapter.in.dto.response.ClientResponseDTO;
import com.guilherme.operadoracartao.card.infra.adapter.out.entity.ClientEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    ClientEntity toEntity(ClientDomain clientDomain);

    ClientDomain toDomain(ClientEntity clientEntity);

    @Mapping(target = "card", expression = "java(toCardDomain(cliente))")
    ClientDomain toDomainFromRequest(ClientRequestDTO client);

    ClientResponseDTO toResponse(ClientDomain client);

    @Mapping(source = "dataVencimentoFatura", target = "dataVencimentoFatura")
    CardDomain toCardDomain(ClientRequestDTO clienteRequestDTO);
}
