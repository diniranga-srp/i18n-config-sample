package com.example.i18n;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Locale;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class GreetingController {

    private final GreetingService greetingService;

    @GetMapping("/greet")
    public String greet(Locale locale) {
        return greetingService.getGreeting(locale);
    }
}
