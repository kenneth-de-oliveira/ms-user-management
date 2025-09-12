package com.example.adapter.out.rest;

import com.example.adapter.out.rest.dto.AddressResponse;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient
public interface FindAddressByPostalCodeClient {

    @GET
    @Path("/{cep}/json")
    AddressResponse find(@PathParam("cep") String postalCode);

}