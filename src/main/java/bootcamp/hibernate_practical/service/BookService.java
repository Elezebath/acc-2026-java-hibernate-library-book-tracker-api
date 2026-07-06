package bootcamp.hibernate_practical.service;

import bootcamp.hibernate_practical.dto.BookResponse;
import bootcamp.hibernate_practical.dto.CreateBookRequest;
import bootcamp.hibernate_practical.dto.UpdateBookRequest;
import bootcamp.hibernate_practical.entity.Book;
import bootcamp.hibernate_practical.exception.BookNotFoundException;
import bootcamp.hibernate_practical.mapper.BookMapper;
import bootcamp.hibernate_practical.repository.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository bookRepository;
    private final BookMapper bookMapper;
    // logger
    private static final Logger logger = LoggerFactory.getLogger(BookService.class);

    public BookService(BookRepository bookRepository, BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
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
        return bookMapper.toResponse(savedBook);
    }

    public List<BookResponse> getAllBooks() {
        // Fetch all books from the repository
        List<Book> books = bookRepository.findAll();
        // Convert each Book entity into BookResponse DTO
        return books.stream().map(bookMapper::toResponse).toList();
    }

    public BookResponse getBookById(Long id) {
        // Find the book by its ID
        // Throw BookNotFoundException if not found
        Book book = bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException("Book not found with id: " + id));

        // Convert the entity to BookResponse
        return bookMapper.toResponse(book);
    }

    public BookResponse updateBook(Long id, UpdateBookRequest request) {
        // Find existing book
        Book book = bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException("Book not found with id: " + id));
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
        return bookMapper.toResponse(updatedBook);
    }

    public void deleteBook(Long id) {
        // Check if book exists before attempting to delete
        if (!bookRepository.existsById(id)) {
            throw new BookNotFoundException("Book not found with id: " + id);
        }
        logger.info("Deleting book entry.");
        bookRepository.deleteById(id);
    }

    public List<BookResponse> findByAuthor(String author) {
        return bookRepository.findByAuthor(author).stream().map(bookMapper::toResponse).toList();
    }

    public List<BookResponse> findAvailableBooks(){
        return bookRepository.findByAvailableTrue().stream().map(bookMapper::toResponse).toList();
    }

    public List<BookResponse> findByPublicationYearGreaterThan(int year) {
        return bookRepository.findByPublicationYearGreaterThan(year).stream().map(bookMapper::toResponse).toList();
    }

    public long getTotalBookCount() {
        return bookRepository.count();
    }
}


