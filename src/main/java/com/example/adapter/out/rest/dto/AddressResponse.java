package com.example.adapter.out.rest.dto;

import lombok.Data;

@Data
public class AddressResponse {
    private String cep;
    private String logradouro;
    private String uf;
    private String localidade;
}