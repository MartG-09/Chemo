package ng.ourChemo.data.models;

import lombok.Data;

@Data
public class User {
    private int id;
    private String fullName;
    private String username;
    private String password;
    private boolean isLoggedIn;

}
