package com.plataformaEspecial.plataformaEspecialDemo.controller;

import com.plataformaEspecial.plataformaEspecialDemo.dto.UserDtoRequest;
import com.plataformaEspecial.plataformaEspecialDemo.dto.UserDtoResponse;
import com.plataformaEspecial.plataformaEspecialDemo.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Valdiacion de usuario", description = "Conjunto de EndPoints para el registro y consulta de usuario")
@RestController
@RequestMapping("/usuario/v1")
public class UserController {

    @Autowired
    public UserService userService;

    @Operation(
            summary = "Registra usuario",
            description = "Realiza el registro del usuario")
    @PostMapping(value = "/")
    public ResponseEntity<UserDtoResponse> save(@Valid @RequestBody UserDtoRequest userDtoRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.saveUser(userDtoRequest));
    }

    @Operation(
            summary = "Consulta si existe el usuario",
            description = "Devuelve si existe el usuario")
    @PostMapping(value = "/validate",produces = "application/json")
    public ResponseEntity<UserDtoResponse> validate(@Valid @RequestBody UserDtoRequest userDtoRequest){
        return ResponseEntity.status(HttpStatus.OK).body(userService.findUser(userDtoRequest));
    }
}
