package com.gabrielcastro.bff_hermes.business;

import com.gabrielcastro.bff_hermes.business.dto.in.EnderecoDTORequest;
import com.gabrielcastro.bff_hermes.business.dto.in.LoginRequestDTO;
import com.gabrielcastro.bff_hermes.business.dto.in.TelefoneDTORequest;
import com.gabrielcastro.bff_hermes.business.dto.in.UsuarioDTORequest;
import com.gabrielcastro.bff_hermes.business.dto.out.EnderecoDTOResponse;
import com.gabrielcastro.bff_hermes.business.dto.out.TelefoneDTOResponse;
import com.gabrielcastro.bff_hermes.business.dto.out.UsuarioDTOResponse;
import com.gabrielcastro.bff_hermes.infrastructure.client.UsuarioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

  private final UsuarioClient client;

  public UsuarioDTOResponse salvaUsuario(UsuarioDTORequest usuarioDTO) {
    return client.salvaUsuario(usuarioDTO);
  }


  public String loginUsuario(LoginRequestDTO usuarioDTO) {
    return client.login(usuarioDTO);
  }


  public UsuarioDTOResponse buscaUsuarioPorEmail(String email, String token) {
    return client.buscaUsuarioPorEmail(email, token);
  }


  public void deletaUsuarioPorEmail(String email, String token) {
    client.deletarUsuarioPorEmail(email, token);
  }


  public UsuarioDTOResponse atualizaDadosUsuario(String token, UsuarioDTORequest dto) {
    return client.atualizaDadosUsuario(dto, token);
  }


  public EnderecoDTOResponse atualizaEndereco(Long idEndereco, EnderecoDTORequest enderecoDTO, String token) {
    return client.atualizaEndereco(enderecoDTO, idEndereco, token);
  }


  public TelefoneDTOResponse atualizaTelefone(Long idTelefone, TelefoneDTORequest dto, String token) {
    return client.atualizaTelefone(dto, idTelefone, token);
  }


  public EnderecoDTOResponse cadastraEndereco(String token, EnderecoDTORequest dto) {
    return client.cadastraEndereco(dto, token);
  }

  public TelefoneDTOResponse cadastraTelefone(String token, TelefoneDTORequest dto) {
    return client.cadastraTelefone(dto, token);
  }
}
