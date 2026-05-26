package com.plataformaEspecialApi2.plataformaEspecialDemo2.repository;

import com.plataformaEspecialApi2.plataformaEspecialDemo2.entity.OperacionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OperacionRepository extends JpaRepository<OperacionEntity,Long> {
    Optional<OperacionEntity> findByReferencia(String referencia);
}
