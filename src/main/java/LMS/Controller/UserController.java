package LMS.Controller;

import LMS.Exception.BookNotFoundException;
import LMS.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import LMS.Entity.User;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserRepo repo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable Integer id){
        return repo.findById(id).orElseThrow(()->new BookNotFoundException("Book Not Found"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginRequest) {
        User user = repo.findByEmail(loginRequest.getEmail());   // find, don't create
        if (user == null || !passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            return ResponseEntity.status(401).body("Invalid email or password");
        }
        return ResponseEntity.ok(user);   // found + password matches → success
    }

    @PostMapping
    public User addUser(@RequestBody User user) {

        System.out.println("==== ADD USER CALLED ====");
        System.out.println(user);

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        User saved = repo.save(user);

        System.out.println("Saved id = " + saved.getId());

        return saved;
    }


    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Integer id) {
        repo.deleteById(id);
        throw new BookNotFoundException ("Student Not Found");

    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Integer id, @RequestBody User user) {

        User existingUser = repo.findById(id)
                .orElseThrow(() -> new BookNotFoundException("User Not Found"));

        existingUser.setUsername(user.getUsername());
        existingUser.setPassword(user.getPassword());
        existingUser.setEmail(user.getEmail());

        return repo.save(existingUser);
    }

}
