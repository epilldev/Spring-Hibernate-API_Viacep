package com.project.teste.service;


import com.project.teste.dto.EnderecoRequest;
import com.project.teste.dto.EnderecoResponse;
import com.project.teste.entity.Endereco;
import com.project.teste.entity.Usuario;
import com.project.teste.exception.RequisicaoNaoEncontradaException;
import com.project.teste.interfaces.iEnderecoService;
import com.project.teste.repository.EnderecoRepositorio;
import com.project.teste.repository.UsuarioRepositorio;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EnderecoService {

    private final iEnderecoService cepService;
    private final EnderecoRepositorio enderecoRepositorio;
    private final UsuarioRepositorio usuarioRepositorio;

    public EnderecoService(iEnderecoService cepService,
                           EnderecoRepositorio enderecoRepositorio,
                           UsuarioRepositorio usuarioRepositorio) {
        this.cepService = cepService;
        this.enderecoRepositorio = enderecoRepositorio;
        this.usuarioRepositorio = usuarioRepositorio;
    }

    public EnderecoResponse criarEndereco(EnderecoRequest request) {

        Usuario usuario = usuarioRepositorio.findByCpf(request.getCpf())
                .orElseThrow(() -> new RequisicaoNaoEncontradaException(
                        "Usuario", "CPF", request.getCpf()));

        Endereco endereco = cepService.buscarPeloCep(request.getCep());

        validarRespostaCep(endereco, request.getCep());

        // Normaliza o CEP para armazenar somente os 8 dígitos
        String cepNormalizado = endereco.getCep().replaceAll("\\D", "");

        if (!cepNormalizado.matches("\\d{8}")) {
            throw new IllegalArgumentException("CEP inválido.");
        }

        endereco.setCep(cepNormalizado);
        endereco.setNumero(request.getNumero());
        endereco.setComplemento(request.getComplemento());
        endereco.setUsuario(usuario);

        enderecoRepositorio.save(endereco);

        return new EnderecoResponse(endereco);
    }

    public EnderecoResponse buscarPorCep(String cep, String numero, String complemento) {

        Endereco endereco = cepService.buscarPeloCep(cep);
        validarRespostaCep(endereco, cep);

        endereco.setNumero(numero);
        endereco.setComplemento(complemento);

        return new EnderecoResponse(endereco);
    }

    private void validarRespostaCep(Endereco endereco, String cep) {
        if (endereco == null || Boolean.TRUE.equals(endereco.getErro())
                || endereco.getCep() == null || endereco.getLocalidade() == null) {
            throw new RequisicaoNaoEncontradaException("Endereco", "CEP", cep);
        }
    }

    public List<EnderecoResponse> buscarPorCpf(String cpf) {

        List<Endereco> enderecos = enderecoRepositorio.findAllByUsuario_Cpf(cpf);

        List<EnderecoResponse> listaResponse = new ArrayList<>(enderecos.size());
        for (Endereco endereco : enderecos) {
            listaResponse.add(new EnderecoResponse(endereco));
        }
        return listaResponse;
    }
}
