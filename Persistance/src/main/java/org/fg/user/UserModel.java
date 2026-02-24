package org.fg.user;


import jakarta.persistence.Table;
import org.fg.BaseModel;

@Table(name = "user")
public class UserModel extends BaseModel {
    private String username;
    private String password;
    private String role;
}
