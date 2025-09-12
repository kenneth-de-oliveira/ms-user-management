package com.example.adapter.out;

import com.example.adapter.out.rest.FindAddressByPostalCodeClient;
import com.example.application.core.domain.Address;
import com.example.application.core.port.out.FindAddressByPostalCodePortOut;
import com.example.common.mapper.AddressMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.NotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.function.Consumer;
import java.util.function.Supplier;

@Slf4j
@ApplicationScoped
@RequiredArgsConstructor
public class FindAddressByPostalCodeAdapterOut implements FindAddressByPostalCodePortOut {

    @Inject
    @RestClient
    private FindAddressByPostalCodeClient findAddressByPostalCodeClient;
    private final AddressMapper mapper;

    @Override
    public Address find(String postalCode) {
        return handleExceptions(
                () -> {
                    log.info("Finding address by postal code: {}", postalCode);
                    var addressResponse = findAddressByPostalCodeClient.find(postalCode);
                    var address = mapper.toDomain(addressResponse);
                    log.info("Address found by postal code: {}", addressResponse);
                    return address;
                },
                ex -> {
                    if (ex instanceof NotFoundException) {
                        handleMessageException("Error finding address by postal code", ex);
                        throw new RuntimeException("Error finding address by postal code: " + ex.getMessage());
                    }
                }
        );
    }

    private <T> T handleExceptions(Supplier<T> supplier, Consumer<Exception> exceptionHandler) {
        try {
            return supplier.get();
        } catch (Exception ex) {
            exceptionHandler.accept(ex);
            throw ex;
        }
    }

    private void handleMessageException(String msg, Exception ex) {
        log.error("{}: {}", msg, ex.getMessage());
    }

}