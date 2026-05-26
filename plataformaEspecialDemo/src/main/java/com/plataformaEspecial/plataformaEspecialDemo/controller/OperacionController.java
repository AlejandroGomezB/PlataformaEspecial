package com.plataformaEspecial.plataformaEspecialDemo.controller;

import com.plataformaEspecial.plataformaEspecialDemo.dto.OperacionDTORequest;
import com.plataformaEspecial.plataformaEspecialDemo.dto.OperacionDtoResponse;
import com.plataformaEspecial.plataformaEspecialDemo.service.OperacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Registro de operaciones", description = "Conjunto de EndPoints para el registro y consulta de operaciones")
@RestController
@RequestMapping("/operacion/v1")
public class OperacionController {

    @Autowired
    public OperacionService operacionService;

    @Operation(
            summary = "Registro de las operaciones",
            description = "Realiza el registro de las operaciones")
    @PostMapping(value = "/",consumes = "application/json",produces = "application/json" )
    public ResponseEntity<OperacionDtoResponse> postOperacion(@Valid @RequestBody OperacionDTORequest operacionDTORequest){
        return ResponseEntity.status(HttpStatus.OK).body(operacionService.save(operacionDTORequest));
    }
}
