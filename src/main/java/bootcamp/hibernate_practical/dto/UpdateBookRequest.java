package bootcamp.hibernate_practical.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateBookRequest {
    @NotBlank(message = "Title is required")
    @Size(min = 2, max = 155, message = "Title must be between 2 and 155 characters")
    private String title;

    @NotBlank(message = "Author is required")
    @Size(min = 2, max = 155, message = "Author must be between 2 and 155 characters")
    private String author;

    @NotBlank(message = "Genre is required")
    @Size(max = 50, message = "Genre must not exceed 50 characters")
    private String genre;

    @NotNull(message = "Publication year is required")
    private Integer publicationYear;

    @NotNull(message = "Availability status is required")
    private Boolean available;
}
