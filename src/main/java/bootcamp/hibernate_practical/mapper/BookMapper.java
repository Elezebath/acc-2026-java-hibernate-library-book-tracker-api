package bootcamp.hibernate_practical.mapper;

import bootcamp.hibernate_practical.dto.BookResponse;
import bootcamp.hibernate_practical.entity.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

    public BookResponse toResponse(Book book) {
        if (book == null) {
            return null;
        }
        return BookResponse.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .genre(book.getGenre())
                .publicationYear(book.getPublicationYear())
                .available(book.isAvailable())
                .build();
    }
}

