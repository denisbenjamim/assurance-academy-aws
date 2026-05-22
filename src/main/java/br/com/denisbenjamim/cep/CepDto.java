package br.com.denisbenjamim.cep;

public record CepDto(
    String cep,
    String logradouro,
    String complemento,
    String bairro,
    String localidade,
    String uf,
    String estado,
    String regiao
) {
}
