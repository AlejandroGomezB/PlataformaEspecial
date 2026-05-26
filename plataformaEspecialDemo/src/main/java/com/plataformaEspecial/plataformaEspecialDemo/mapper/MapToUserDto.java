package com.plataformaEspecial.plataformaEspecialDemo.mapper;

import com.plataformaEspecial.plataformaEspecialDemo.dto.UserDtoRequest;
import com.plataformaEspecial.plataformaEspecialDemo.entity.UserEntity;

import java.time.Instant;

public class MapToUserDto {
    //dto -entidad
    public static UserEntity toEntity(UserDtoRequest userDtoRequest) {
        UserEntity userEntity = new UserEntity();
        userEntity.setUsuario(userDtoRequest.name());
        userEntity.setPassword(userDtoRequest.password());
        return userEntity;
    }
}
