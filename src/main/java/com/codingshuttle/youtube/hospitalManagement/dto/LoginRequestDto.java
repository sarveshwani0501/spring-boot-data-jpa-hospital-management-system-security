package com.codingshuttle.youtube.hospitalManagement.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
public class LoginRequestDto {
    private String username;
    private String password;
}
