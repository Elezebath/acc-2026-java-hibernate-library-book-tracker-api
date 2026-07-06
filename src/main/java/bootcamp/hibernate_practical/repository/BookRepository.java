package bootcamp.hibernate_practical.repository;

import bootcamp.hibernate_practical.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // add a method for finding books by author
    List<Book> findByAuthor(String author);
    //add a method for finding available books
    List<Book> findByAvailableTrue();
    // add a method for finding books published after a certain year
    List<Book> findByPublicationYearGreaterThan(int year);
}


