package com.example.movie.controller;

import com.example.movie.model.User;
import com.example.movie.repository.VideoRepository;
import com.example.movie.patterns.proxy.VideoPlayer;
import com.example.movie.patterns.decorator.VideoDisplay;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.beans.factory.annotation.Qualifier;

@Controller
@RequiredArgsConstructor
public class MovieController {

    private final VideoRepository videoRepository;

    @Qualifier("proxyVideoPlayer") 
    private final VideoPlayer videoPlayerProxy;

    @GetMapping("/")
    public String home(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        model.addAttribute("videos", videoRepository.findAll());
        return "home";
    }

    @GetMapping("/watch/{id}")
    public String watch(@PathVariable("id") Long id, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        try {
            // This is where Proxy and Decorator Patterns are used
            VideoDisplay display = videoPlayerProxy.playVideo(id, user);
            model.addAttribute("displayData", display.getDisplayData());
            return "watch";
        } catch (RuntimeException ex) {
            model.addAttribute("error", ex.getMessage());
            return "error";
        }
    }
}
