package com.plataformaEspecial.plataformaEspecialDemo.service;

import com.plataformaEspecial.plataformaEspecialDemo.dto.UserDtoRequest;
import com.plataformaEspecial.plataformaEspecialDemo.dto.UserDtoResponse;
import com.plataformaEspecial.plataformaEspecialDemo.entity.UserEntity;
import com.plataformaEspecial.plataformaEspecialDemo.mapper.MapToUserDto;
import com.plataformaEspecial.plataformaEspecialDemo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public UserDtoResponse findUser(UserDtoRequest userDtoRequest){
        Optional<UserEntity> userEntity = userRepository.findByNameAndPassword(userDtoRequest.name(),userDtoRequest.password());
        if(userEntity.isPresent()){
            return new UserDtoResponse(true);
        }
        return new UserDtoResponse(false);
    }

    public UserDtoResponse saveUser(UserDtoRequest userDtoRequest){
        if(!findUser(userDtoRequest).isUsuario()){
            UserEntity userEntity = userRepository.save(MapToUserDto.toEntity(userDtoRequest));
            return new UserDtoResponse(true);
        }
        return new UserDtoResponse(false);
    }
}
