package nhom10.laquoc.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import nhom10.laquoc.entities.Book;
import nhom10.laquoc.repositories.IBookRepository;

@Service
@RequiredArgsConstructor
@Transactional
public class BookService {

    private final IBookRepository bookRepository;

    // Lấy tất cả sách
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Lấy sách theo ID
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    // Thêm sách mới
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    // Cập nhật sách
    public Book updateBook(Book book) {
        return bookRepository.save(book);
    }

    // Xóa sách
    public void deleteBookById(Long id) {
        bookRepository.deleteById(id);
    }

    // --- MỚI THÊM: Tìm kiếm sách ---
    public List<Book> searchBooks(String keyword) {
        return bookRepository.searchBook(keyword);
    }
}
