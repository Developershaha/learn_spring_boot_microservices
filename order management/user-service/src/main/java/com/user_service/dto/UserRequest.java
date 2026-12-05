package com.user_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserRequest(

        @NotNull(message = "Name is required")
        @Size(max = 10,message = "Name can not excced 100 characters")
        String name,
        @NotBlank(message = "Email is required")
        @Email(message = "Please provide a valid email")
        @Size(max = 150,message = "Email can not excced 150 characters ")
        String email,

        @Size(max = 20,message = "Phone number can not exceed 20 characters")
        String phone
) {


}
