package vn.fpoly.library_management.dto.User;

import lombok.Data;

@Data
public class UserResponse {

    private Long id;
    private String username;
    private String password;
    private String email;
    private String role;
}
