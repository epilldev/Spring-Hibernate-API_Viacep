package com.project.teste.controller;

import com.project.teste.dto.EnderecoRequest;
import com.project.teste.dto.EnderecoResponse;
import com.project.teste.service.EnderecoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/enderecos")
@Tag(name = "Endereços", description = "Cadastro e consulta de endereços")
@SecurityRequirement(name = "basicAuth")
public class EnderecoController {

    private final EnderecoService enderecoService;

    public EnderecoController(EnderecoService enderecoService) {
        this.enderecoService = enderecoService;
    }

    /*
     * Criar endereço
     */
    @PostMapping
    @Operation(summary = "Cadastrar endereço", description = "Consulta o CEP no ViaCEP e associa o endereço ao usuário informado pelo CPF.")
    public ResponseEntity<EnderecoResponse> criar(@Valid @RequestBody EnderecoRequest request) {

        EnderecoResponse response = enderecoService.criarEndereco(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /*
     * Buscar endereço por CEP
     */
    @GetMapping("/cep/{cep}")
    @Operation(summary = "Consultar endereço por CEP", description = "Busca os dados do endereço no ViaCEP. Número e complemento são informados na consulta e não são persistidos.")
    public ResponseEntity<EnderecoResponse> buscarPorCep(
            @Parameter(description = "CEP com 8 dígitos", example = "01001000") @PathVariable("cep") String cep,
            @Parameter(description = "Número do imóvel", example = "100") @RequestParam("numero") String numero,
            @Parameter(description = "Complemento do endereço", example = "Apto 12") @RequestParam(value = "complemento", required = false) String complemento) {

        EnderecoResponse response = enderecoService.buscarPorCep(cep, numero, complemento);

        return ResponseEntity.ok(response);
    }

    /*
     * Buscar endereços por CPF
     */
    @GetMapping
    @Operation(summary = "Listar endereços por CPF", description = "Retorna os endereços cadastrados para o CPF informado.")
    public ResponseEntity<List<EnderecoResponse>> buscarPorCpf(
            @Parameter(description = "CPF válido com 11 dígitos", example = "52998224725") @RequestParam("cpf") String cpf) {

        List<EnderecoResponse> lista = enderecoService.buscarPorCpf(cpf);

        return ResponseEntity.ok(lista);
    }
}
