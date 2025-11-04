package com.camonndev.aprendendoSpring.infrastructure.repository;

import com.camonndev.aprendendoSpring.infrastructure.entity.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnderecoRepository extends JpaRepository<Endereco, Long> {
}
