package com.example.application.usecase;

import com.example.application.core.domain.User;
import com.example.application.core.dto.Email;
import com.example.application.core.port.in.CreateUserPortIn;
import com.example.application.core.port.out.CreateUserPortOut;
import com.example.application.core.port.out.EmailServicePortOut;
import com.example.application.core.port.out.FindAddressByPostalCodePortOut;

public class CreateUserUseCase implements CreateUserPortIn {

    private final CreateUserPortOut createUserPortOut;
    private final FindAddressByPostalCodePortOut findAddressByPostalCodePortOut;
    private final EmailServicePortOut emailServicePortOut;

    public CreateUserUseCase(
            CreateUserPortOut createUserPortOut,
            FindAddressByPostalCodePortOut findAddressByPostalCodePortOut,
            EmailServicePortOut emailServicePortOut) {
        this.createUserPortOut = createUserPortOut;
        this.findAddressByPostalCodePortOut = findAddressByPostalCodePortOut;
        this.emailServicePortOut = emailServicePortOut;
    }

    @Override
    public User create(User user) {
        var address = findAddressByPostalCodePortOut.find(user.getAddress().getPostalCode());
        user.setAddress(address);
        user = createUserPortOut.create(user);
        emailServicePortOut.send(
                Email.builder()
                        .to(user.getEmail())
                        .subject("Registration Successful")
                        .text("Welcome " + user.getName() + ", your registration was successful!")
                        .build()
        );
        return user;
    }

}