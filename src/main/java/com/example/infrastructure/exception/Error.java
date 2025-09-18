package com.example.infrastructure.exception;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Error {
    private String  code;
    private String  reason;
    private String  message;
    private Integer status;
}