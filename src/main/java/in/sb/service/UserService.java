package in.sb.service;

import in.sb.entities.User;

public interface UserService {

    User registerUser(User user);

    User loginUser(String email, String password);
}