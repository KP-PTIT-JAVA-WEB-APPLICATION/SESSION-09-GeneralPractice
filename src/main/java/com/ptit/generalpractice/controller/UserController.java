package com.ptit.generalpractice.controller;

import com.ptit.generalpractice.service.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/users/")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("login")
    public String showFormLogin() {
        return "users/login";
    }

    @PostMapping("login")
    public String login(
        @RequestParam("username") String username,
        @RequestParam("password") String password,
        HttpServletResponse response,
        Model model
    ) {
        boolean isAuthenticated = userService.login(username, password);

        if (isAuthenticated) {
            Cookie cookie = new Cookie("username", username);

            cookie.setMaxAge(7 * 24 * 60 * 60);
            cookie.setPath("/");
            cookie.setSecure(true);
            cookie.setHttpOnly(true);

            response.addCookie(cookie);

            return "redirect:/";
        } else {
            model.addAttribute("error", "Tài khoản hoặc mật khẩu không chính xác!");
            return "users/login";
        }
    }
}
