package com.gabrielcastro.bff_hermes.infrastructure.client;


import com.gabrielcastro.bff_hermes.business.dto.out.TarefasDTOResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "notificacao", url = "${notificacao.url}")
public interface EmailClient {

  void enviarEmail(@RequestBody TarefasDTOResponse dto);

}