package vn.fpoly.library_management.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.fpoly.library_management.entity.User;

import java.util.Optional;
import java.util.OptionalInt;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    Optional<User> findByEmail(String email);

    Optional<User> findByUsernameAndEmail(String username, String email);
}
