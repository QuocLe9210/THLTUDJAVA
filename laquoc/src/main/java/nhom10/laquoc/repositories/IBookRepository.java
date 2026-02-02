package nhom10.laquoc.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import nhom10.laquoc.entities.Book;

@Repository
public interface IBookRepository extends JpaRepository<Book, Long> {

    // Tìm kiếm theo Title HOẶC Author HOẶC Category
    @Query("""
        SELECT b FROM Book b
        WHERE b.title LIKE %?1%
        OR b.author LIKE %?1%
        OR b.category.name LIKE %?1%
    """)
    List<Book> searchBook(String keyword);
}
