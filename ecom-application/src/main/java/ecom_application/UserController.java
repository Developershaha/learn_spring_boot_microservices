package ecom_application;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> getAllUserList = userService.fetchUserList();

        if (getAllUserList == null) {
            ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(userService.fetchUserList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getuser(@PathVariable Long id) {
        return ResponseEntity.ok(userService.fetchUser(id));
    }

    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody User user) {
        userService.addUser(user);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("User added successfully");
    }
}
