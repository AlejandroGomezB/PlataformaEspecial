package com.plataformaEspecialApi2.plataformaEspecialDemo2.service;

import com.plataformaEspecialApi2.plataformaEspecialDemo2.dto.OperacionRequestDto;
import com.plataformaEspecialApi2.plataformaEspecialDemo2.dto.OperacionResponseDto;
import com.plataformaEspecialApi2.plataformaEspecialDemo2.entity.OperacionEntity;
import com.plataformaEspecialApi2.plataformaEspecialDemo2.exception.ErrorException;
import com.plataformaEspecialApi2.plataformaEspecialDemo2.mapper.MapToOperacionDto;
import com.plataformaEspecialApi2.plataformaEspecialDemo2.repository.OperacionRepository;
import com.plataformaEspecialApi2.plataformaEspecialDemo2.util.AESUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class OperacionService {
    @Autowired
    private OperacionRepository operacionRepository;

    @Value("${secretKey}")
    public String aesKey;

    //public final SecretKey secretKey = new SecretKeySpec(aesKey.getBytes(), "AES");

    public OperacionResponseDto postOperacion(OperacionRequestDto operacion){
        try{
            OperacionEntity operacionEntity = MapToOperacionDto.toEntity(operacion);
            operacionEntity.setEstatus("Aprobado");
            //operacionEntity.setSecreto(AESUtil.decrypt(operacionEntity.getSecreto(),secretKey));
            if(getByReferencia(operacionEntity.getReferencia()) == null){
                OperacionEntity savedEntity = operacionRepository.save(operacionEntity);
                return  MapToOperacionDto.toDto(savedEntity);
            }else{
                throw new ErrorException("Ya existe un Operacion con esa referencia");
            }
        }catch (Exception e) {
            throw new ErrorException(e.getMessage());
        }
    }

    public OperacionResponseDto patchOperacion(OperacionRequestDto operacion) {
        OperacionEntity operacionEntity = getByReferencia(operacion.referencia());
        if(operacionEntity != null){
            operacionEntity = MapToOperacionDto.toEntity(operacion);
            OperacionEntity savedEntity = operacionRepository.save(operacionEntity);
            return MapToOperacionDto.toDto(savedEntity);
        }else{
            throw new ErrorException("Ya existe un Operacion con esa referencia");
        }
    }

    public OperacionEntity getByReferencia(String referencia){
        Optional<OperacionEntity> getEntity = operacionRepository.findByReferencia(referencia);
        return getEntity.orElse(null);
    }

    public List<OperacionResponseDto> getAll(){
        List<OperacionEntity> registroEntities = operacionRepository.findAll();
        List<OperacionResponseDto> registroDtoResponses = new ArrayList<>();
        for(OperacionEntity registroEntity : registroEntities){
            registroDtoResponses.add(MapToOperacionDto.toDto(registroEntity));
        }
        return registroDtoResponses;
    }


}
