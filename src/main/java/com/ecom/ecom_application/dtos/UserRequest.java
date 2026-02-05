package com.ecom.ecom_application.dtos;

import lombok.Data;

@Data

public class UserRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private AddressDTO address;
}
