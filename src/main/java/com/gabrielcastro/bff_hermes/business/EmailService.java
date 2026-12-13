package com.gabrielcastro.bff_hermes.business;


import com.gabrielcastro.bff_hermes.business.dto.out.TarefasDTOResponse;
import com.gabrielcastro.bff_hermes.infrastructure.client.EmailClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

  private final EmailClient emailClient;

  public void enviaEmail(TarefasDTOResponse dto) {
    emailClient.enviarEmail(dto);
  }

}
