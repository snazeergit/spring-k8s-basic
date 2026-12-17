package com.nt.service;

import org.springframework.stereotype.Service;

import java.time.LocalTime;

@Service
public class WishMessageServiceImpl implements WishMessageService {

    @Override
    public String greetMessage(String name) {
        int hour = LocalTime.now().getHour();

        String greeting;
        if (hour < 12) {
            greeting = "🌞 Good Morning";
        } else if (hour < 16) {
            greeting = "☀️  Good Afternoon";
        } else if (hour < 19) {
            greeting = "🌘  Good Evening";
        } else {
            greeting = "🌙  Good Night";
        }
        return greeting + ", " + name + "!";
    }
}
