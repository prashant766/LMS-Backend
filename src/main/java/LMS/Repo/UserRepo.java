package LMS.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import LMS.Entity.User;
import java.util.Optional;

public interface UserRepo extends JpaRepository<User,Integer> {

    Optional<User> findByUsername(String username);
    User findByEmail(String email);
}
