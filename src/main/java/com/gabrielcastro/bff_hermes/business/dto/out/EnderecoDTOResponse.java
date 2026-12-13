package com.gabrielcastro.bff_hermes.business.dto.out;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EnderecoDTOResponse {

  private Long id;
  private String logradouro;
  private String numero;
  private String complemento;
  private String cidade;
  private String estado;
  private String cep;
}
