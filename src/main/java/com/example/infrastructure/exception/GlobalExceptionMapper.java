package com.example.infrastructure.exception;

import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotAllowedException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;
import java.util.Optional;

@Slf4j
@Provider
public class GlobalExceptionMapper implements ExceptionMapper<Exception> {

    private static final Map<Class<? extends Exception>, ExceptionMapping> EXCEPTION_MAPPINGS = Map.of(
            NotFoundException.class, new ExceptionMapping(GenericErrorsEnum.NOT_FOUND, Response.Status.NOT_FOUND),
            NotAllowedException.class, new ExceptionMapping(GenericErrorsEnum.METHOD_NOT_ALLOWED, Response.Status.METHOD_NOT_ALLOWED),
            BadRequestException.class, new ExceptionMapping(GenericErrorsEnum.BAD_REQUEST, Response.Status.BAD_REQUEST),
            UnsupportedOperationException.class, new ExceptionMapping(GenericErrorsEnum.METHOD_NOT_IMPLEMENTED, Response.Status.NOT_IMPLEMENTED)
    );

    @Override
    public Response toResponse(Exception ex) {
        var exception = this.findException(ex).orElse(new ExceptionMapping(GenericErrorsEnum.ERROR_GENERIC, Response.Status.INTERNAL_SERVER_ERROR));
        var error = this.buildError(exception.errorEnum(), exception.status().getStatusCode(), ex.getMessage());
        log.error(error.toString(), ex);

        return Response
                .status(exception.status())
                .entity(error)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }

    private Optional<ExceptionMapping> findException(Exception ex) {
        return EXCEPTION_MAPPINGS.entrySet()
                .stream()
                .filter(entry -> entry.getKey().isAssignableFrom(ex.getClass()))
                .map(Map.Entry::getValue)
                .findFirst();
    }

    private Error buildError(GenericErrorsEnum errorEnum, int statusCode, String exceptionMessage) {
        return Error.builder()
                .code(errorEnum.getCode())
                .reason(errorEnum.getReason())
                .message(exceptionMessage != null ? errorEnum.getInfo().concat(": " + exceptionMessage) : errorEnum.getInfo())
                .status(statusCode)
                .build();
    }
}