package sprinboot.blogsystem.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sprinboot.blogsystem.API.ApiException;
import sprinboot.blogsystem.Model.User;
import sprinboot.blogsystem.Repository.UserRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;


    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    public void addUser(User user) {
        user.setRegistrationDate(LocalDate.now());
        userRepository.save(user);
    }


    public void updateUser(Integer id, User user) {
        User oldUser = userRepository.findUserById(id);
        if (oldUser == null) {
            throw new ApiException("Cannot find user with selected ID");
        }


        oldUser.setUsername(user.getUsername());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        oldUser.setRegistrationDate(LocalDate.now());
        userRepository.save(oldUser);
    }

    public void deleteUser(Integer id) {
        User user = userRepository.findUserById(id);
        if (user == null) {
            throw new ApiException("Cannot find user with selected ID");
        }

        userRepository.delete(user);
    }

    public List<User> getUsersRegisteredAfter(LocalDate date) {
        List<User> users = userRepository.getUsersRegisteredAfter(date);
        if (users.isEmpty()) {
            throw new ApiException("Cannot find registered user after selected date");
        }

        return users;
    }

    public User getUserByUsername(String username) {
        User user = userRepository.getUserByUsername(username);
        if (user == null) {
            throw new ApiException("Cannot find user with selected username");
        }
        return user;
    }

    public User checkLogin(String username, String password) {
        User user = userRepository.checkLogin(username, password);
        if (user == null) {
            throw new ApiException("Invalid username or password");
        }
        return user;
    }
}
