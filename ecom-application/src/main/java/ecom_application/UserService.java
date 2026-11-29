package ecom_application;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private List<User> userList = new ArrayList<>();

    public List<User> fetchUserList() {
        return userList;
    }


    public Optional<User> fetchUser(long id) {

        return userList.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }

    public List<User> addUser(User user){
        userList.add(user);
        return userList;
    }

    public boolean updateUser(Long id,User updateUser){
        return userList.stream()
                .filter(user->user.getId().equals(id))
                .findFirst()
                .map(existingUser->{
                    existingUser.setFirstName(updateUser.getFirstName());
                    existingUser.setLastName(updateUser.getLastName());
                    return true;
                }).orElse(false);
    }
}
