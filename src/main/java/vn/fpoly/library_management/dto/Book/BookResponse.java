package vn.fpoly.library_management.dto.Book;



import lombok.Data;
import vn.fpoly.library_management.entity.BookStatus;


@Data
public class BookResponse {

    private Long id;

    private String title;
    private String description;
    private int publish_year;
    private int total_quantity;
    private int available_quantity;

    private BookStatus status;
    private String image;

    private Long authorId;
    private Long categoryId;

}
