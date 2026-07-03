package bootcamp.hibernate_practical.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@AllArgsConstructor
@Getter
@Builder
public class BookResponse {
    private Long id;
    private String title;
    private String author;
    private String genre;
    private int publicationYear;
    private boolean available;
}
