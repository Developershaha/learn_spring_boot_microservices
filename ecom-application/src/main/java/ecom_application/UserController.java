package ecom_application;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> getAllUsers(){
        return userService.fetchUserList();
    }

    @PostMapping
    public List<User> createUser(@RequestBody User user){

        return userService.addUser(user);
    }
}
