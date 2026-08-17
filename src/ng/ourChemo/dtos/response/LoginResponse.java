package ng.ourChemo.dtos.response;

import lombok.Data;

@Data
public class LoginResponse {
    private String username;
    private boolean isLoggedIn;

}
