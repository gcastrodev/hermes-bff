package com.gabrielcastro.bff_hermes.infrastructure.client.config;


import com.gabrielcastro.bff_hermes.infrastructure.exceptions.BusinessException;
import com.gabrielcastro.bff_hermes.infrastructure.exceptions.ConflictException;
import com.gabrielcastro.bff_hermes.infrastructure.exceptions.ForbiddenException;
import com.gabrielcastro.bff_hermes.infrastructure.exceptions.ResourceNotFoundException;
import com.gabrielcastro.bff_hermes.infrastructure.exceptions.UnauthorizedException;
import feign.Response;
import feign.codec.ErrorDecoder;

public class FeignError implements ErrorDecoder {
  @Override
  public Exception decode(String methodKey, Response response) {
    switch (response.status()) {
      case 409:
        return new ConflictException("Erro atributo já existente ");
      case 404:
        return new ResourceNotFoundException("Erro atributo não encontrado ");
      case 403:
        return new ForbiddenException("Erro usuário sem permissão ");
      case 401:
        return new UnauthorizedException("Erro usuário não autorizado ");
      default:
        return new BusinessException("Erro de servidor ");
    }
  }
}
