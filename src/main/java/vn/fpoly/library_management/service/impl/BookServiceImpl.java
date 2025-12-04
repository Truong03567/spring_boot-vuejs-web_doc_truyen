package vn.fpoly.library_management.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import vn.fpoly.library_management.dto.Book.BookRequest;
import vn.fpoly.library_management.dto.Book.BookResponse;
import vn.fpoly.library_management.entity.Author;
import vn.fpoly.library_management.entity.Book;
import vn.fpoly.library_management.entity.Category;
import vn.fpoly.library_management.exception.CustomResourceNotFound;
import vn.fpoly.library_management.repo.AuthorRepository;
import vn.fpoly.library_management.repo.BookRepository;
import vn.fpoly.library_management.repo.CategoryRepository;
import vn.fpoly.library_management.service.BookService;


import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;


    @Override
    public BookResponse createBook(BookRequest bookRequest) {
        Author author = authorRepository.findById(bookRequest.getAuthorId())
                .orElseThrow(() -> new RuntimeException("Author not found"));
        Category category = categoryRepository.findById(bookRequest.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        Book book = modelMapper.map(bookRequest, Book.class);

        book.setAuthor(author);
        book.setCategory(category);

        bookRepository.save(book);
        return modelMapper.map(book, BookResponse.class);
    }

    @Override
    public List<BookResponse> findAllBooks() {
        return bookRepository.findAll().stream().map(
            book -> modelMapper.map(book , BookResponse.class)
        ).toList();
    }

    @Override
    public BookResponse findBookById(Long id) {
        return bookRepository.findById(id).stream().map(
                book -> modelMapper.map(book , BookResponse.class)).findAny().orElseThrow(() -> new RuntimeException("Book not found"));
    }

    @Override
    public BookResponse updateBook(BookRequest bookRequest, Long id) {
        return bookRepository.findById(id).map(
                b -> {
                    if(bookRequest.getTitle() != null)b.setTitle(bookRequest.getTitle());
                    if(bookRequest.getDescription() != null)b.setDescription(bookRequest.getDescription());
                    if(bookRequest.getTotal_quantity() != 0)b.setTotal_quantity(bookRequest.getTotal_quantity());
                    if(bookRequest.getAvailable_quantity() != 0)b.setAvailable_quantity(bookRequest.getAvailable_quantity());
                    if(bookRequest.getStatus() != null)b.setStatus(bookRequest.getStatus());
                    if(bookRequest.getImage() != null)b.setImage(bookRequest.getImage());

                    bookRepository.save(b);
                    return modelMapper.map(b, BookResponse.class);
                }).orElseThrow(() -> new CustomResourceNotFound("Book not found for this id: " + id));
    }

    @Override
    public void DeleteBook(Long id) {
        if(!bookRepository.existsById(id)) {
            throw new RuntimeException("Book not found");
        }
        bookRepository.deleteById(id);
    }
}
