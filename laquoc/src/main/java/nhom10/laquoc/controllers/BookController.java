package nhom10.laquoc.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import nhom10.laquoc.entities.Book;
import nhom10.laquoc.services.BookService;
import nhom10.laquoc.services.CategoryService;

@Controller
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;
    private final CategoryService categoryService;

    // 1. Hiển thị danh sách + Tìm kiếm
    @GetMapping
    public String showAllBooks(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        List<Book> books;
        if (keyword != null && !keyword.isEmpty()) {
            books = bookService.searchBooks(keyword);
        } else {
            books = bookService.getAllBooks();
        }
        model.addAttribute("books", books);
        model.addAttribute("keyword", keyword);
        return "book/list";
    }

    // 2. Form thêm sách
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "book/add";
    }

    // 3. Xử lý thêm sách
    @PostMapping("/add")
    public String addBook(@Valid @ModelAttribute("book") Book book, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAllCategories());
            return "book/add";
        }
        bookService.addBook(book);
        return "redirect:/books";
    }

    // 4. Form sửa sách
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Book book = bookService.getBookById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid book Id:" + id));
        model.addAttribute("book", book);
        model.addAttribute("categories", categoryService.getAllCategories());
        return "book/edit";
    }

    // 5. Xử lý sửa sách (ĐÃ FIX TRIỆT ĐỂ LỖI TẠO MỚI)
    @PostMapping("/edit/{id}")
    public String updateBook(@PathVariable("id") Long id,
            @Valid @ModelAttribute("book") Book book,
            BindingResult result,
            Model model) {
        // Nếu có lỗi nhập liệu (vd: để trống, giá âm)
        if (result.hasErrors()) {
            book.setId(id); // Giữ lại ID để form không bị lỗi
            model.addAttribute("categories", categoryService.getAllCategories());
            return "book/edit";
        }

        // --- CÁCH KHẮC PHỤC CHÍNH XÁC NHẤT ---
        // Bước 1: Tìm cuốn sách cũ đang nằm trong Database
        Book existingBook = bookService.getBookById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy sách có ID: " + id));

        // Bước 2: Cập nhật thông tin mới từ Form vào cuốn sách cũ đó
        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setPrice(book.getPrice());
        existingBook.setCategory(book.getCategory());

        // Bước 3: Lưu lại (Lúc này Hibernate sẽ hiểu là UPDATE vì existingBook đã được quản lý)
        bookService.updateBook(existingBook);

        return "redirect:/books";
    }

    // 6. Xóa sách
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable("id") Long id) {
        bookService.deleteBookById(id);
        return "redirect:/books";
    }
}
