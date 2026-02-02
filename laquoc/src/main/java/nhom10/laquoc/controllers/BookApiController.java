package nhom10.laquoc.controllers;

import lombok.RequiredArgsConstructor;
import nhom10.laquoc.dtos.BookDto;
import nhom10.laquoc.entities.Book;
import nhom10.laquoc.entities.Category;
import nhom10.laquoc.services.BookService;
import nhom10.laquoc.services.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/books")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class BookApiController {

    private final BookService bookService;
    private final CategoryService categoryService;

    // 1. Lấy danh sách (GET)
    @GetMapping
    public ResponseEntity<List<BookDto>> getAllBooks() {
        List<BookDto> list = bookService.getAllBooks().stream()
                .map(BookDto::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    // 2. Lấy chi tiết 1 cuốn (GET)
    @GetMapping("/{id}")
    public ResponseEntity<BookDto> getBookById(@PathVariable Long id) {
        return bookService.getBookById(id)
                .map(BookDto::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. Thêm sách (POST)
    @PostMapping
    public ResponseEntity<BookDto> createBook(@RequestBody BookDto dto) {
        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setPrice(dto.getPrice());

        if (dto.getCategoryId() != null) {
            // Set category reference by id to avoid depending on CategoryService method signature
            Category cat = new Category();
            cat.setId(dto.getCategoryId());
            book.setCategory(cat);
        }

        bookService.addBook(book); // Nếu báo đỏ, kiểm tra hàm addBook trong BookService
        return ResponseEntity.ok(BookDto.fromEntity(book));
    }

    // 4. Sửa sách (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<BookDto> updateBook(@PathVariable Long id, @RequestBody BookDto dto) {
        Book book = bookService.getBookById(id).orElse(null);
        if (book == null) {
            return ResponseEntity.notFound().build();
        }

        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setPrice(dto.getPrice());

        if (dto.getCategoryId() != null) {
            // Set category reference by id to avoid depending on CategoryService method signature
            Category cat = new Category();
            cat.setId(dto.getCategoryId());
            book.setCategory(cat);
        }

        bookService.updateBook(book);
        return ResponseEntity.ok(BookDto.fromEntity(book));
    }

    // 5. Xóa sách (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBookById(id);
        return ResponseEntity.ok().build();
    }
}
