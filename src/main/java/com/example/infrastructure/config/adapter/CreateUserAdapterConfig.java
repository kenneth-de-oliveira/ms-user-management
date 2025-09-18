package com.example.infrastructure.config.adapter;

import com.example.application.core.port.out.CreateUserPortOut;
import com.example.application.core.port.out.EmailServicePortOut;
import com.example.application.core.port.out.FindAddressByPostalCodePortOut;
import com.example.application.usecase.CreateUserUseCase;
import jakarta.enterprise.context.Dependent;
import jakarta.enterprise.inject.Default;

@Dependent
public class CreateUserAdapterConfig {

    @Default
    public CreateUserUseCase createUserUseCase(CreateUserPortOut createUserPortOut, FindAddressByPostalCodePortOut findAddressByPostalCodePortOut, EmailServicePortOut emailServicePortOut) {
        return new CreateUserUseCase(createUserPortOut, findAddressByPostalCodePortOut, emailServicePortOut);
    }

}