package com.gabrielcastro.bff_hermes.business;


import com.gabrielcastro.bff_hermes.business.dto.in.TarefasDTORequest;
import com.gabrielcastro.bff_hermes.business.dto.out.TarefasDTOResponse;
import com.gabrielcastro.bff_hermes.business.enums.StatusNotificacao;
import com.gabrielcastro.bff_hermes.infrastructure.client.TarefasClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefasService {

  private final TarefasClient tarefasClient;

  public TarefasDTOResponse gravarTarefa(String token, TarefasDTORequest dto) {
    return tarefasClient.salvar(dto, token);
  }


  public List<TarefasDTOResponse> buscaTarefasAgendadasPorPeriodo(LocalDateTime dataInicial,
                                                                  LocalDateTime dataFinal,
                                                                  String token) {
    return tarefasClient.buscaListaDeTarefasPorPeriodo(dataInicial, dataFinal, token);
  }


  public List<TarefasDTOResponse> buscarTarefasPorEmail(String token) {
    return tarefasClient.buscaTarefasPorEmail(token);
  }


  public void deletaTarefaPorId(String id, String token) {
    tarefasClient.deletaTarefaPorId(id, token);
  }


  public TarefasDTOResponse alteraStatus(StatusNotificacao status, String id, String token) {
    return tarefasClient.alteraStatusNotificacao(status, id, token);
  }

  public TarefasDTOResponse updateTarefas(TarefasDTORequest dto, String id, String token) {
    return tarefasClient.updateTarefas(dto, id, token);
  }
}
