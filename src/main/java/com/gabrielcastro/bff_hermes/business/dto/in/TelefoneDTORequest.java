package com.gabrielcastro.bff_hermes.business.dto.in;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TelefoneDTORequest {

  private String numero;
  private String ddd;
}
