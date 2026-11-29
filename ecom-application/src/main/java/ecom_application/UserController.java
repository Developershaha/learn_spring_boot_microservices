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
        return userService.fetchUser(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody User user) {
        userService.addUser(user);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("User added successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateUser(
            @PathVariable Long id,
            @RequestBody User user) {

        boolean updatedFlag = userService.updateUser(id, user);

        if (updatedFlag) {
            return ResponseEntity
                    .ok("User updated successfully");
        } else {
            return ResponseEntity
                    .notFound()
                    .build();
        }
    }

}
