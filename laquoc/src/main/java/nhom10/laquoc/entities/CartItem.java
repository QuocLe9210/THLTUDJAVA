package nhom10.laquoc.entities;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@ToString
@RequiredArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "cart_item")
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_id", nullable = false)
    @ToString.Exclude
    private Cart cart;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @Column(name = "quantity", nullable = false)
    private Integer quantity = 1;

    @Column(name = "price")
    private Double price;

    // Tính subtotal cho item này
    public Double getSubtotal() {
        return price * quantity;
    }

    // Set price từ book
    @PrePersist
    @PreUpdate
    public void setBookPrice() {
        if (book != null && price == null) {
            this.price = book.getPrice();
        }
    }
}
