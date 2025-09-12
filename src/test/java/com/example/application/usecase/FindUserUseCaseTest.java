package com.example.application.usecase;

import com.example.application.core.domain.User;
import com.example.application.core.port.out.FindUserPortOut;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

class FindUserUseCaseTest {

    @Mock
    private FindUserPortOut findUserPortOut;

    private FindUserUseCase findUserUseCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        findUserUseCase = new FindUserUseCase(findUserPortOut);
    }

    @Test
    void shouldReturnUserWhenFound() {
        User user = new User("123", "Nome","joao@gmail.com", null);
        when(findUserPortOut.findByDocument("123")).thenReturn(Optional.of(user));

        assertDoesNotThrow(() -> findUserUseCase.findByDocument("123"));

    }

    @Test
    void shouldThrowExceptionWhenNotFound() {
        when(findUserPortOut.findByDocument("123")).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> findUserUseCase.findByDocument("123"));
    }
}