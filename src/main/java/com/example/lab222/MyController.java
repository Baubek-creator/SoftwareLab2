package com.example.lab222;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class MyController {
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("items", java.util.List.of(
                new Item(1L, "Laptop", "Powerful gaming laptop", 1500.0),
                new Item(2L, "iPhone", "Latest smartphone", 900.0),
                new Item(3L, "Headphones", "Noise cancelling headphones", 200.0),
                new Item(4L, "Watch", "best watches", 400.0),
                new Item(5L,"Rollan","The most stupid man in the world",0)

        ));
        return "index";
    }
}