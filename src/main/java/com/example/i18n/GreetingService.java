package com.example.i18n;

import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class GreetingService {

    private final MessageSource messageSource;

    public String getGreeting(Locale locale) {
        return messageSource.getMessage(
                "app.greeting",
                null,
                locale
        );
    }
}

