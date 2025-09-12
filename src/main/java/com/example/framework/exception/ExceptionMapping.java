package com.example.framework.exception;

import jakarta.ws.rs.core.Response;

public record ExceptionMapping(
        GenericErrorsEnum errorEnum,
        Response.Status status
) {
}