package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/index")
    public String trangChu() {
        return "index"; // Sẽ tìm file index.html trong thư mục templates
    }
}