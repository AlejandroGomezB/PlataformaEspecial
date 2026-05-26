package com.plataformaEspecial.plataformaEspecialDemo.repository;

import com.plataformaEspecial.plataformaEspecialDemo.entity.UserEntity;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends CrudRepository<UserEntity, Long> {
    @Query("select u from UserEntity u where u.usuario = ?1 and u.password = ?2")
    Optional<UserEntity> findByNameAndPassword(String name,String password);
}
