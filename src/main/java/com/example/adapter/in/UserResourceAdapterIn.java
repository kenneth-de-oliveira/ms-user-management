package com.example.adapter.in;

import com.example.adapter.in.dto.UserRequest;
import com.example.adapter.in.dto.UserResponse;
import com.example.application.core.port.in.CreateUserPortIn;
import com.example.common.mapper.UserMapper;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Path("/api/v1/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RequiredArgsConstructor
public class UserResourceAdapterIn {

    private final CreateUserPortIn createUserPortIn;
    private final UserMapper mapper;

    @POST
    public UserResponse create(UserRequest userRequest) {
        log.info("Creating user: {}", userRequest);
        var user = mapper.toDomain(userRequest);
        user = createUserPortIn.create(user);
        var userResponse = mapper.toResponse(user);
        log.info("Created user: {}", user);
        return userResponse;
    }

}