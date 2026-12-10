package io.github.dp.planeja.dominio.cartao;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.dp.planeja.dominio.cartao.model.CartaoEntity;

public interface CartaoRepository extends JpaRepository<CartaoEntity, UUID> {

}
