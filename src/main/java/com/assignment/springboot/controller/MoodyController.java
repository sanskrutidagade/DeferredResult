package com.assignment.springboot.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.async.DeferredResult;

import java.util.concurrent.ThreadLocalRandom;

    @RestController
    public class MoodyController {
        @GetMapping("/moody")
        public ResponseEntity<String> moody(@RequestParam(required = false) Integer mood) throws InterruptedException {
            // mood = ThreadLocalRandom.current().nextInt(4);
            if (mood == 0) return ResponseEntity.ok("Happy: here is your data");
            if (mood == 1) {
                Thread.sleep(3000);
                return ResponseEntity.ok("Lazy: here it is... finally");
            }
            if (mood==2) return ResponseEntity.status(500).body("Angry: not today");
            if (mood <= 0 || mood > 3) {
                return ResponseEntity.badRequest().body("Mood should be between 0 and 3");
            }
            return ResponseEntity.status(404).body("Confused");
        }
    }
