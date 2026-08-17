package ng.ourChemo.dtos.request;

import lombok.Data;

@Data
public class RegisterUserRequest {
    private String fullName;
    private String username;
    private String password;

}
