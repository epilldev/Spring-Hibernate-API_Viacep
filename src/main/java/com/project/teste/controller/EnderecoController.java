package com.project.teste.controller;

import com.project.teste.dto.EnderecoRequest;
import com.project.teste.dto.EnderecoResponse;
import com.project.teste.service.EnderecoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/enderecos")
public class EnderecoController {

    private final EnderecoService enderecoService;

    public EnderecoController(EnderecoService enderecoService) {
        this.enderecoService = enderecoService;
    }

    /*
     * Criar endereço
     */
    @PostMapping
    public ResponseEntity<EnderecoResponse> criar(@Valid @RequestBody EnderecoRequest request) {

        EnderecoResponse response = enderecoService.criarEndereco(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /*
     * Buscar endereço por CEP
     */
    @GetMapping("/cep/{cep}")
    public ResponseEntity<EnderecoResponse> buscarPorCep(
            @PathVariable String cep,
            @RequestParam String numero,
            @RequestParam(required = false) String complemento) {

        EnderecoResponse response = enderecoService.buscarPorCep(cep, numero, complemento);

        return ResponseEntity.ok(response);
    }

    /*
     * Buscar endereços por CPF
     */
    @GetMapping
    public ResponseEntity<List<EnderecoResponse>> buscarPorCpf(
            @RequestParam String cpf) {

        List<EnderecoResponse> lista = enderecoService.buscarPorCpf(cpf);

        return ResponseEntity.ok(lista);
    }
}
