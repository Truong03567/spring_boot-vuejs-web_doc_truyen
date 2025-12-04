package vn.fpoly.library_management.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "borrow_record")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BorrowRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private LocalDate borrowDate;

    private LocalDate returnDate;

    private LocalDate actualReturnDate;

    private enum BorrowStatus {
        REQUESTED,
        APPROVED,
        BORROWED,
        RETURNED,
        OVERDUE,
        REJECTED
    }

    @Enumerated(EnumType.STRING)
    private BorrowStatus borrowStatus;
}

