package com.plataformaEspecial.plataformaEspecialDemo.service;

import com.plataformaEspecial.plataformaEspecialDemo.dto.OperacionDTORequest;
import com.plataformaEspecial.plataformaEspecialDemo.dto.OperacionDtoResponse;
import com.plataformaEspecial.plataformaEspecialDemo.exception.ErrorException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

@Service
@RequiredArgsConstructor
public class OperacionService {

    private final RestClient restClient;

    public OperacionDtoResponse save(OperacionDTORequest operacionDTORequest){
        try {
            return restClient.post()
                    .uri("/operacion/v1/") // Endpoint real
                    .body(operacionDTORequest)
                    .retrieve()
                    .body(OperacionDtoResponse.class);
        } catch (RestClientResponseException ex) {
            if (ex.getStatusCode().is4xxClientError()) {
                throw new ErrorException("Operacion no encontrada");
            }
            if (ex.getStatusCode().is5xxServerError()) {
                throw new ErrorException("Error en el servicio remoto");
            }
            throw new ErrorException("Error al consumir el servicio");
        }
    }
}
