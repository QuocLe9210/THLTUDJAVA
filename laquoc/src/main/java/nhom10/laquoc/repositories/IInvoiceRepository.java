package nhom10.laquoc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import nhom10.laquoc.entities.Invoice;

@Repository
public interface IInvoiceRepository extends JpaRepository<Invoice, Long> {
}
