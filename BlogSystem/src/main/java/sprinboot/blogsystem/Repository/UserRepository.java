package sprinboot.blogsystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sprinboot.blogsystem.Model.User;

import java.time.LocalDate;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Integer> {

    User findUserById(Integer id);

    boolean existsById(Integer id);

    @Query("select u from User u where u.registrationDate > ?1")
    List<User> getUsersRegisteredAfter(LocalDate date);

    @Query("select u from User u where u.username = ?1")
    User getUserByUsername(String username);

    @Query("select u from User u where u.username = ?1 and u.password = ?2")
    User checkLogin(String username, String password);
}
