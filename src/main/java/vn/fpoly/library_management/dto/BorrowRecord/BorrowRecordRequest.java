package vn.fpoly.library_management.dto.BorrowRecord;

import lombok.Data;

import java.time.LocalDate;

@Data
public class BorrowRecordRequest {
    private Long bookId;
    private Long userId;
    private LocalDate borrowDate;
    private LocalDate returnDate;
    private LocalDate actualReturnDate;
    private String borrowStatus;
}
