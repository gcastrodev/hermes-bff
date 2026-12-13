package com.gabrielcastro.bff_hermes.business.dto.in;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EnderecoDTORequest {

  private String logradouro;
  private String numero;
  private String complemento;
  private String cidade;
  private String estado;
  private String cep;
}
