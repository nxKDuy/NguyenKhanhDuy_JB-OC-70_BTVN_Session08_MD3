package com.example.library_management.dto;

import com.example.library_management.validation.ExistingBookId;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BorrowCreateDTO {
    @NotBlank(message = "Username is required")
    private String username;
    
    @ExistingBookId
    private Long bookId;
}
