package com.example.session11.entity.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
@NoArgsConstructor
@lombok.Getter
@Setter
@Builder
public class ApiResponse <T>{
    private boolean success;
    private String message;
    private T data;
    private HttpStatus httpStatus;
}
