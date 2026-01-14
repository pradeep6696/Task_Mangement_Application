package org.example.taskmanager.Controllers;

import org.example.taskmanager.DTOs.UserDto;
import org.example.taskmanager.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegisterViewController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public String registerUser(@RequestParam String name,
                               @RequestParam String username,
                               @RequestParam String password) {

        UserDto userDto = new UserDto();
        userDto.setName(name);
        userDto.setEmail(username);
        userDto.setPassword(password);

        userService.createUser(userDto);

        return "redirect:/login";
    }

}
