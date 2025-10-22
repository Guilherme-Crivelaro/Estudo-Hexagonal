package com.guilherme.operadoracartao.card.application.service;

import com.guilherme.operadoracartao.card.application.port.out.IClientRepositoryOUT;
import com.guilherme.operadoracartao.card.domain.CardDomain;
import com.guilherme.operadoracartao.card.domain.ClientDomain;
import com.guilherme.operadoracartao.card.infra.adapter.in.IClientService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClientService {

    private final IClientRepositoryOUT clienteRepository;
    private final GeraDadosCartaoService geraCartao;

    @Override
    @Transactional
    public ClientDomain solicitarCartao(ClientDomain cliente) {
        if (clienteRepository.findByEmail(cliente.getEmail())) {
            throw new IllegalArgumentException("Usuário já possui um cartão.");
        }

        CardDomain cartao = geraCartao.gerarParaCliente(cliente);
        cliente.setCartao(cartao);
        return clienteRepository.save(cliente);
    }

    @Override
    @Transactional
    public ClientDomain findByCpf(String cpf) {
        return clienteRepository.findByCPF(cpf).
                orElseThrow(()-> new IllegalArgumentException("Cliente não encontrado"));
    }
}
