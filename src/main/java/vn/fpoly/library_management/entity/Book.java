package vn.fpoly.library_management.entity;


import jakarta.persistence.*;
import lombok.*;
import org.springframework.web.ErrorResponse;

@Entity
@Table(name = "books")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String title;

    @Column(columnDefinition = "NVARCHAR(MAX)")
    private String description;

    private int publish_year;

    private int total_quantity;

    private int available_quantity;

    private String image;

    @Enumerated(EnumType.STRING)
    private BookStatus status;

    @ManyToOne
    @JoinColumn(name = "author_id")
    private Author author;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

}
