package ua.edu.duan.test_practic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ua.edu.duan.test_practic.entity.UserEntity;
import ua.edu.duan.test_practic.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;


@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public void createUser(@RequestParam String login,
                           @RequestParam String name,
                           @RequestParam String email) {
        userService.addUser(login, name, email);
    }

    @GetMapping("/search")
    public List<UserEntity> getUsersByName(@RequestParam String name) {
        return userService.getUsersByName(name);
    }

    @GetMapping("/All")
    public List<UserEntity> getAllUsers(){
        return userService.getAllUsers();
    }
    @GetMapping
    public UserEntity getUser(@RequestParam String login){
        return userService.getUser(login);
    }

    @PatchMapping
    public void updateUserName(@RequestParam String login,
                               @RequestParam String name) {
        userService.updateUserName(login, name);
    }
    @DeleteMapping
    public void deleteUser(@RequestParam String login) {
        userService.deleteUser(login);
    }
}