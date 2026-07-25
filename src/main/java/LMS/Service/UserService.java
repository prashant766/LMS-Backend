package LMS.Service;

import LMS.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import LMS.Entity.User;

import java.util.List;

public class UserService {

    @Autowired
    private UserRepo repo;

    public User registerUser(User user){
        return repo.save(user);
    }

    public List<User> getAllUser(){
        return repo.findAll();
    }

    // Get User By Id
    public User getUserById(Integer id){
        return repo.findById(id).orElse(null);
    }


    // Delete User
    public String deleteUser(Integer id){
        repo.deleteById(id);
        return "User Deleted";
    }

}
