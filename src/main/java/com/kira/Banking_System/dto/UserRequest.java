package com.kira.Banking_System.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequest {
    private String firstname;
    private String lastname;
    private String email;
    private String username;
    private String password;
    private String gender;
    private String stateOfOrigin;
    private String address;
    private String phoneNumber;

}
