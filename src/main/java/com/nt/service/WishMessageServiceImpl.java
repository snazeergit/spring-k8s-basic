package com.nt.service;

import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.time.ZoneId;

@Service
public class WishMessageServiceImpl implements WishMessageService {

    @Override
    public String greetMessage(String name) {
        //For consistent India time regardless of the container’s timezone
        int hour = LocalTime.now(ZoneId.of("Asia/Kolkata")).getHour();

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
