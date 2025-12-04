package vn.fpoly.library_management.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomErrorResponse {

    private LocalDateTime timestamp;
    private int status;
    private String errors;
    private String message;
    private String path;
    private String detail;
}
