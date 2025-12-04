package vn.fpoly.library_management.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.fpoly.library_management.entity.Author;


public interface AuthorRepository extends JpaRepository<Author, Long> {
}
