package web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import web.model.User;
import web.service.UserService;

@Controller
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public String listUsers(Model model) {
        model.addAttribute("users", userService.listUsers());
        return "users";
    }
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("user", new User());
        return "addUser";
    }
    @PostMapping("/add")
    public String addUser(@RequestParam String name, @RequestParam String email) {
        userService.add(new User(name, email));
        return "redirect:/users";
    }
    @PostMapping("/delete")
    public String deleteUser(@RequestParam Long id) {
        userService.delete(id);
        return "redirect:/users";
    }
    @PostMapping("/edit")
        public String updateUser(@RequestParam Long id, @RequestParam String name, @RequestParam String email) {
        User user = new User(name, email);
        user.setId(id);
        userService.update(user);
        return "redirect:/users";
    }
    @GetMapping("/edit")
    public String showEditForm(@RequestParam Long id, Model model) {
        model.addAttribute("user", userService.getUserById(id));
        return "editUser";
    }



}
