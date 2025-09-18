package com.example.shared.mapper;

import com.example.adapter.in.dto.UserRequest;
import com.example.adapter.in.dto.UserResponse;
import com.example.adapter.out.repository.entity.UserEntity;
import com.example.application.core.domain.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "cdi", uses = AddressMapper.class)
public interface UserMapper {

    @Mapping(source = "addressEntity", target = "address")
    User toDomain(UserEntity userEntity);

    @Mapping(source = "postalCode", target = "address.postalCode")
    User toDomain(UserRequest userRequest);

    @Mapping(source = "address", target = "addressEntity")
    UserEntity toEntity(User user);

    @Mapping(source = "address", target = "userAddressResponse")
    UserResponse toResponse(User user);

}
