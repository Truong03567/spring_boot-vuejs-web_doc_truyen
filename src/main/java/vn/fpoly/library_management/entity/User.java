package vn.fpoly.library_management.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private String password;

    private String email;

    private enum UserRole{
        USER, ADMIN
    }

    @Enumerated(EnumType.STRING)
    private UserRole role;
}
