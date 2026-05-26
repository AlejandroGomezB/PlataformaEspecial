package com.plataformaEspecialApi2.plataformaEspecialDemo2.mapper;

import com.plataformaEspecialApi2.plataformaEspecialDemo2.dto.OperacionRequestDto;
import com.plataformaEspecialApi2.plataformaEspecialDemo2.dto.OperacionResponseDto;
import com.plataformaEspecialApi2.plataformaEspecialDemo2.entity.OperacionEntity;
import com.plataformaEspecialApi2.plataformaEspecialDemo2.util.AESUtil;
import org.springframework.beans.factory.annotation.Value;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.concurrent.ThreadLocalRandom;

public class MapToOperacionDto {

    public static OperacionResponseDto toDto(OperacionEntity operacionEntity) {
        return  new OperacionResponseDto(
                operacionEntity.getId().toString(),
                operacionEntity.getEstatus(),
                operacionEntity.getReferencia(),
                operacionEntity.getOperacion()
        );
    }

    public static OperacionEntity toEntity(OperacionRequestDto operacionRequestDto) {
        OperacionEntity  operacionEntity = new OperacionEntity();
        operacionEntity.setCliente(operacionRequestDto.cliente());
        operacionEntity.setOperacion(operacionRequestDto.operacion());
        operacionEntity.setImporte(operacionRequestDto.importe());
        operacionEntity.setSecreto(operacionRequestDto.secreto());
        if(operacionRequestDto.referencia() == null || operacionRequestDto.referencia().isEmpty()  ){
            operacionEntity.setReferencia(String.valueOf(ThreadLocalRandom.current().nextInt(100000, 1000000)));
        }else{
            operacionEntity.setReferencia(operacionRequestDto.referencia());
        }

        return operacionEntity;
    }
}
