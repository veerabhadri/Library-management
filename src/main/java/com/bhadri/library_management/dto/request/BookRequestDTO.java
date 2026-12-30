package com.bhadri.library_management.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookRequestDTO {

    @NotBlank(message = "Book title is required")
    private String title;
    @NotBlank(message = "ISBN is required")
    @Pattern(regexp = "^(?:[0-9]{10}|[0-9]{13})$", message = "ISBN must contain 10 or 13 digits")
    private String isbn;
    @NotNull(message = "Author Id is required")
    @Positive(message = "Author Id must be positive")
    private Long authorId;
    @NotNull(message = "Total Copies is required")
    @Min(value = 1, message = "Total Copies must be atleast 1")
    private Long totalCopies;

}
