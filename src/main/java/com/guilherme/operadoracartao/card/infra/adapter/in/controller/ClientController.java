package com.guilherme.operadoracartao.card.infra.adapter.in.controller;

import com.guilherme.operadoracartao.card.domain.ClientDomain;
import com.guilherme.operadoracartao.card.infra.adapter.in.IClientService;
import com.guilherme.operadoracartao.card.infra.adapter.in.mapper.ClientMapper;
import com.guilherme.operadoracartao.card.infra.adapter.in.dto.request.ClientRequestDTO;
import com.guilherme.operadoracartao.card.infra.adapter.in.dto.response.ClientResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/client")
@RequiredArgsConstructor
public class ClientController {

    private final IClientService iClientService;
    private final ClientMapper mapper;

    @PostMapping
    public ResponseEntity<ClientResponseDTO> solicitaCartao(@RequestBody ClientRequestDTO clienteRequestDTO) {
        mapper.toResponse(iClientService.solicitarCartao(mapper.toDomainFromRequest(clienteRequestDTO)));
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<ClientResponseDTO> buscaClientePorCpf(@RequestParam String cpf) {
        ClientDomain cliente = iClientService.findByCpf(cpf);
        return ResponseEntity.ok(mapper.toResponse(cliente));
    }

}
