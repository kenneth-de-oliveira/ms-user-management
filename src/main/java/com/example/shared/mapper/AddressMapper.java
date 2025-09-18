package com.example.shared.mapper;

import com.example.adapter.out.rest.dto.AddressResponse;
import com.example.adapter.out.repository.entity.AddressEntity;
import com.example.application.core.domain.Address;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "cdi")
public interface AddressMapper {

    Address toDomain(AddressEntity addressEntity);

    @Mapping(source = "cep", target = "postalCode")
    @Mapping(source = "logradouro", target = "street")
    @Mapping(source = "localidade", target = "city")
    @Mapping(source = "uf", target = "state")
    Address toDomain(AddressResponse addressResponse);

    AddressEntity toEntity(Address address);

    AddressResponse toResponse(Address address);

}