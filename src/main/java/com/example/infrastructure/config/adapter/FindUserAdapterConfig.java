package com.example.infrastructure.config.adapter;

import com.example.application.core.port.out.FindUserPortOut;
import com.example.application.usecase.FindUserUseCase;
import jakarta.enterprise.context.Dependent;
import jakarta.enterprise.inject.Default;

@Dependent
public class FindUserAdapterConfig {

    @Default
    public FindUserUseCase findUserUseCase(FindUserPortOut findUserPortOut) {
        return new FindUserUseCase(findUserPortOut);
    }

}