package com.live_coding.demo.owners.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record OwnerRequest(
        @NotBlank (message = "Name is required")
        @Size(min=2, max=50, message="Name must be between 2 and 50 characters")
        String name,

        @NotBlank (message = "Surname is required")
        @Size(min=2, max=50, message= "Surname must be between 2 and 50 characters")
        String surname,

        @NotBlank (message = "Email is required")
        String email
) {
}
