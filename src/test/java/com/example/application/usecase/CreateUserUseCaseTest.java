package com.example.application.usecase;

import com.example.application.core.domain.Address;
import com.example.application.core.domain.User;
import com.example.application.core.dto.Email;
import com.example.application.core.port.out.CreateUserPortOut;
import com.example.application.core.port.out.EmailServicePortOut;
import com.example.application.core.port.out.FindAddressByPostalCodePortOut;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

class CreateUserUseCaseTest {

    @Mock
    private CreateUserPortOut createUserPortOut;

    @Mock
    private FindAddressByPostalCodePortOut findAddressByPostalCodePortOut;

    @Mock
    private EmailServicePortOut emailServicePortOut;

    private CreateUserUseCase createUserUseCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        createUserUseCase = new CreateUserUseCase(createUserPortOut, findAddressByPostalCodePortOut, emailServicePortOut);
    }

    @Test
    void shouldCreateUserSuccessfully() {
        Address address = new Address("Rua A", "cidade A", "Estado B", "123");
        User user = new User("123", "joao", "joao@gmail.com", address);

        when(createUserPortOut.create(Mockito.any(User.class))).thenReturn(user);
        when(findAddressByPostalCodePortOut.find(Mockito.anyString())).thenReturn(address);
        doNothing().when(emailServicePortOut).send(Mockito.any(Email.class));

        assertDoesNotThrow(() -> createUserUseCase.create(user));
    }

    @Test
    void shouldThrowExceptionWhenCreationFails() {
        User user = new User("123", "Nome", "joao@gmail.com", null);
        when(createUserPortOut.create(Mockito.any(User.class))).thenThrow(new RuntimeException("Erro ao criar usuário"));

        assertThrows(RuntimeException.class, () -> createUserUseCase.create(user));
    }
}