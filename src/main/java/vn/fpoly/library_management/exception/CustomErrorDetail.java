package vn.fpoly.library_management.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
public class CustomErrorDetail {

    private LocalDateTime timestamp;
    private String message;
    private String detail;
}
