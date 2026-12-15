package org.example.dto;

import lombok.Data;

//DTO - data transfer object
// this DTO is for signup
@Data
public class AppUserDTO {
   private String fullName;
   private String userName;
   private String password;
}
