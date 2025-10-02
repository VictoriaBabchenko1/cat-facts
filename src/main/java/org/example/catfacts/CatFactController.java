package org.example.catfacts;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class CatFactController {
    private final CatFactService service;

    public CatFactController(CatFactService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/fetch")
    public String fetchFacts(@RequestParam("limit") int limit, Model model) {
        List<String> facts = service.fetchFacts(limit);
        service.saveFacts(facts);
        model.addAttribute("facts", facts);
        return "index";
    }

    @GetMapping("/facts")
    public String allFacts(Model model) {
        model.addAttribute("facts", service.getAllFacts());
        return "facts";
    }
}
