package com.example.adapter.in;

import com.example.adapter.in.dto.UserRequest;
import com.example.adapter.in.dto.UserResponse;
import com.example.application.core.port.in.CreateUserPortIn;
import com.example.application.core.port.in.FindUserPortIn;
import com.example.shared.mapper.UserMapper;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import static jakarta.ws.rs.core.Response.Status.CREATED;

@Slf4j
@Path("/api/v1/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RequiredArgsConstructor
public class UserResourceAdapterIn {

    private final CreateUserPortIn createUserPortIn;
    private final FindUserPortIn findUserPortIn;
    private final UserMapper mapper;

    @POST
    public Response create(UserRequest userRequest) {
        log.info("Creating user: {}", userRequest);
        var user = mapper.toDomain(userRequest);
        user = createUserPortIn.create(user);
        var userResponse = mapper.toResponse(user);
        log.info("Created user: {}", userResponse);
        return Response.status(CREATED)
                .entity(userResponse)
                .build();
    }

    @GET
    public UserResponse findByDocument(@QueryParam("document") String document) {
        log.info("Finding user by document: {}", document);
        var user = findUserPortIn.findByDocument(document);
        var userResponse = mapper.toResponse(user);
        log.info("Found user: {}", user);
        return userResponse;
    }

}