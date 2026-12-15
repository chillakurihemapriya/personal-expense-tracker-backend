package org.example.dto;

import lombok.Data;

//DTO - data transfer object
// this DTO is for login
@Data
public class AuthDTO {
    private String userName;
    private String password;
}
