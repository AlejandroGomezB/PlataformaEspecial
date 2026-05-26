package com.plataformaEspecialApi2.plataformaEspecialDemo2.controller;

import com.plataformaEspecialApi2.plataformaEspecialDemo2.dto.OperacionRequestDto;
import com.plataformaEspecialApi2.plataformaEspecialDemo2.dto.OperacionResponseDto;
import com.plataformaEspecialApi2.plataformaEspecialDemo2.service.OperacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Registro de operaciones", description = "Conjunto de EndPoints para el registro y consulta de operaciones")
@RestController
@RequestMapping("/operacion/v1")
public class OperacionController {

    @Autowired
    private OperacionService operacionService;

    @Operation(
            summary = "Registra los participantes",
            description = "Realiza el registro del participante")
    @PostMapping(value = "/")
    public ResponseEntity<OperacionResponseDto> save(@Valid @RequestBody OperacionRequestDto registroDtoRequest){
        return ResponseEntity.status(HttpStatus.OK).body(operacionService.postOperacion(registroDtoRequest));
    }

    @Operation(
            summary = "Registra los participantes",
            description = "Realiza el registro del participante")
    @PatchMapping(value = "/")
    public ResponseEntity<OperacionResponseDto> patch(@Valid @RequestBody OperacionRequestDto registroDtoRequest){
        return ResponseEntity.status(HttpStatus.OK).body(operacionService.postOperacion(registroDtoRequest));
    }

    @Operation(
            summary = "Consulta los participantes registrados",
            description = "Devuelve la lista de todos los participantes registrados")
    @GetMapping(value = "/",produces = "application/json")
    public ResponseEntity<List<OperacionResponseDto>> getAll(){
        return ResponseEntity.status(HttpStatus.OK).body(operacionService.getAll());
    }

}
