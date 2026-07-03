package bootcamp.hibernate_practical.service;

import bootcamp.hibernate_practical.dto.BookResponse;
import bootcamp.hibernate_practical.dto.CreateBookRequest;
import bootcamp.hibernate_practical.dto.UpdateBookRequest;
import bootcamp.hibernate_practical.entity.Book;
import bootcamp.hibernate_practical.repository.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository bookRepository;
    // logger
    private static final Logger logger = LoggerFactory.getLogger(BookService.class);

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public BookResponse createBook(CreateBookRequest request) {
        Book book = new Book(
                request.getTitle(),
                request.getAuthor(),
                request.getGenre(),
                request.getPublicationYear(),
                true
        );
        Book savedBook = bookRepository.save(book);
        logger.info("Created new book entry.");
        return mapToResponse(savedBook);
    }

    public List<BookResponse> getAllBooks() {
        // Fetch all books from the repository
        List<Book> books = bookRepository.findAll();
        // Convert each Book entity into BookResponse DTO
        return books.stream().map(this::mapToResponse).toList();
    }

    public BookResponse getBookById(Long id) {
        // Find the book by its ID
        // Throw RuntimeException if not found
        Book book = bookRepository.findById(id).orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

        // Convert the entity to BookResponse
        return mapToResponse(book);
    }

    public BookResponse updateBook(Long id, UpdateBookRequest request) {
        // Find existing book
        Book book = bookRepository.findById(id).orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
        // Update its fields
        book.setAuthor(request.getAuthor());
        book.setTitle(request.getTitle());
        book.setGenre(request.getGenre());
        book.setPublicationYear(request.getPublicationYear());
        book.setAvailable(request.getAvailable());
        // Save the updated entity
        Book updatedBook = bookRepository.save(book);
        logger.info("Updated book entry.");
        // Convert to BookResponse
        return mapToResponse(updatedBook);
    }

    public void deleteBook(Long id) {
        logger.info("Deleting book entry.");
        bookRepository.deleteById(id);
    }

    public List<BookResponse> findByAuthor(String author) {
        return bookRepository.findByAuthor(author).stream().map(this::mapToResponse).toList();
    }

    public List<BookResponse> findAvailableBooks(){
        return bookRepository.findByAvailableTrue().stream().map(this::mapToResponse).toList();
    }

    private BookResponse mapToResponse(Book book) {
        if (book != null) {
            return BookResponse.builder()
                    .id(book.getId())
                    .title(book.getTitle())
                    .author(book.getAuthor())
                    .genre(book.getGenre())
                    .publicationYear(book.getPublicationYear())
                    .available(book.isAvailable())
                    .build();
        }
        return null;
    }
}
