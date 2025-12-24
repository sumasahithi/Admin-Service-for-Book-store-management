package Admin.Service.Application.Admin_Service.service;

import Admin.Service.Application.Admin_Service.model.Book;
import Admin.Service.Application.Admin_Service.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {
    @Autowired
    private BookRepository bookRepository;

    public Book addBook(Book book) {
        return bookRepository.save(book);

    }

}
