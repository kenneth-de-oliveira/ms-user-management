package com.example.adapter.out.rest;

import com.example.adapter.out.rest.dto.EmailRequest;
import jakarta.ws.rs.POST;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient
public interface EmailServiceClient {

    @POST
    void send(EmailRequest emailRequest);

}