package com.example.common.mapper;

import com.example.adapter.out.rest.dto.EmailRequest;
import com.example.application.core.dto.Email;
import org.mapstruct.Mapper;

@Mapper(componentModel = "cdi")
public interface EmailMapper {

    EmailRequest toRequest(Email email);

}