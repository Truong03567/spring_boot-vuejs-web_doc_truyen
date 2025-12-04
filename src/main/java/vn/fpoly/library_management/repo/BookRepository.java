package vn.fpoly.library_management.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.fpoly.library_management.entity.Book;


public interface BookRepository extends JpaRepository<Book, Long> {
}
