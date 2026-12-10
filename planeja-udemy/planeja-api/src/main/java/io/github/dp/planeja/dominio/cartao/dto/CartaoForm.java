package io.github.dp.planeja.dominio.cartao.dto;

import io.github.dp.planeja.dominio.cartao.model.BandeiraCartao;

// Data Acess Object (DTO) - objeto de transferencia de dados
//apenas os dados que vao ser preenchidos no formulario
public record CartaoForm(String nome, BandeiraCartao bandeira) {

}
