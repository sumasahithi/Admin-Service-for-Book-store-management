package Admin.Service.Application.Admin_Service.repository;

import Admin.Service.Application.Admin_Service.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByIssued(boolean issued);
}
