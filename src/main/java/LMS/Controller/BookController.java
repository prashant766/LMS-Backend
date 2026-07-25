package LMS.Controller;

import LMS.Entity.Book;
import LMS.Entity.User;
import LMS.Exception.BookNotFoundException;
import LMS.Repo.BookRepo;
import LMS.Repo.UserRepo;
import org.springframework.beans.factory.annotation.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookRepo repo;

    @Autowired
    private UserRepo userRepo;


    @GetMapping
    public List<Book> getAllBook(){
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id){
        return repo.findById(id).orElseThrow(()->new BookNotFoundException("BOOK NOT FOUND"));
    }

    @GetMapping("/user/{userId}")
    public List<Book> getBooksByUser(@PathVariable Integer userId) {
        return repo.findByUserId(userId);
    }



    @PostMapping("/{userId}")
    public Book addBook(@PathVariable Integer userId,
                        @RequestBody Book book) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        book.setUser(user);

        return repo.save(book);
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable int id, @RequestBody Book b) {

        Book book = repo.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found"));

        book.setBookName(b.getBookName());
        book.setBookAuthor(b.getBookAuthor());
        book.setBookPrice(b.getBookPrice());

        return repo.save(book);
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id){

        if(repo.existsById(id)){
            repo.deleteById(id);
            return "BOOK DELETED SUCCESSFULLY";
        }
        throw new BookNotFoundException("BOOK NOT FOUND");
    }



}
