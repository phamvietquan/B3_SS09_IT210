package com.example.b3_ss09_it210.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ThemeController {

    @GetMapping("/")
    public String homePage(
            @CookieValue(value = "theme", defaultValue = "light") String theme,
            Model model) {
        model.addAttribute("currentTheme", theme);
        return "index";
    }

    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("themeOption") String themeOption, HttpServletResponse response) {
        Cookie themeCookie = new Cookie("theme", themeOption);
        themeCookie.setMaxAge(30 * 24 * 60 * 60);
        themeCookie.setPath("/");
        themeCookie.setHttpOnly(true);
        response.addCookie(themeCookie);

        return "redirect:/";
    }
}