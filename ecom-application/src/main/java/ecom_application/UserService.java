package ecom_application;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private List<User> userList = new ArrayList<>();

    public List<User> fetchUserList() {
        return userList;
    }


    public User fetchUser(long id) {
        for(User user:userList) {
            if (user.getId().equals(id)) {
                return user;
            }
        }
        return null;
    }

    public List<User> addUser(User user){
        userList.add(user);
        return userList;
    }
}
