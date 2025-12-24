package Admin.Service.Application.Admin_Service.controller;

import Admin.Service.Application.Admin_Service.model.Book;
import Admin.Service.Application.Admin_Service.repository.BookRepository;
import Admin.Service.Application.Admin_Service.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class AdminController {
        @Autowired
        private AdminService adminService;

        @PostMapping("/add")
        public ResponseEntity<Book> addBook(@RequestBody Book book) {
            return ResponseEntity.ok(adminService.addBook(book));
        }

    }
