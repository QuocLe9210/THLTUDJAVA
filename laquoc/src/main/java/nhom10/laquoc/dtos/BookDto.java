package nhom10.laquoc.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import nhom10.laquoc.entities.Book;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookDto {

    private Long id;
    private String title;
    private String author;
    private Double price;
    private String categoryName;
    private Long categoryId;

    // Hàm chuyển từ Entity (Database) sang DTO (API)
    public static BookDto fromEntity(Book book) {
        return BookDto.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .price(book.getPrice())
                .categoryName(book.getCategory() != null ? book.getCategory().getName() : "Chưa phân loại")
                .categoryId(book.getCategory() != null ? book.getCategory().getId() : null)
                .build();
    }
}
