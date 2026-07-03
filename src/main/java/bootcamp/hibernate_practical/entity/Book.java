package bootcamp.hibernate_practical.entity;

import jakarta.persistence.*;
import lombok.*;
import jakarta.validation.constraints.Size;

@Entity
@Table(
        name = "books",

        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_title_author",
                        columnNames = {"title", "author"}
                )
        }
)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Data
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @Size(min = 2, max = 155, message = "Title must be between 2 and 155 characters")
    private String title;


    @Column(nullable = false)
    @Size(min = 2, max = 155, message = "Author name must be between 2 and 155 characters")
    private String author;

    @Column(nullable = false, length = 50)
    private String genre;


    @Column(nullable = false)
    private int publicationYear;

    @Column(nullable = false)
    private boolean available;

    public Book(String title, String author, String genre, int publicationYear, boolean available) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.publicationYear = publicationYear;
        this.available = available;
    }
}


