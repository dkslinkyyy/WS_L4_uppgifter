package se.dakowall.ws_uppg_l4;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class UserController {

    private List<User> users = new ArrayList<>(
            Arrays.asList(
                    new User(1L, "dawid", "abc123", true),
                    new User(2L, "foe", "abc123", true),
                    new User(3L, "aop", "abc123", true)
            )
    );

    @GetMapping("/newUser/{username}")
    public User getUser(@PathVariable String username) {
        return new User(1L, username, "abc123", true);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable long id) {
        boolean removed = users.removeIf(user -> user.ID() == id);
        return removed ? "User deleted" : "User not found";
    }


}
