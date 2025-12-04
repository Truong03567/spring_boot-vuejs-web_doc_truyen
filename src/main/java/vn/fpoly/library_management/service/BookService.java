package vn.fpoly.library_management.service;

import org.springframework.stereotype.Service;
import vn.fpoly.library_management.dto.Book.BookRequest;
import vn.fpoly.library_management.dto.Book.BookResponse;


import java.util.List;

@Service
public interface BookService {

    BookResponse createBook(BookRequest bookRequest);

    List<BookResponse> findAllBooks();

    BookResponse findBookById(Long id);

    BookResponse updateBook(BookRequest bookRequest , Long id);

    void DeleteBook(Long id);


}
