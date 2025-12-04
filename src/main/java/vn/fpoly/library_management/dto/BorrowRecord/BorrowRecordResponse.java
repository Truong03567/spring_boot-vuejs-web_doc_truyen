package vn.fpoly.library_management.dto.BorrowRecord;

import lombok.Data;

import java.time.LocalDate;

@Data
public class BorrowRecordResponse {

    private Long id;
    private Long bookId;
    private Long userId;
    private LocalDate borrowDate;
    private LocalDate returnDate;
    private LocalDate actualReturnDate;
    private String borrowStatus;

}
