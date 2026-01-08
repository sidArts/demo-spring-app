package com.ltimindtree.demo.controller;

import com.ltimindtree.demo.dto.GreetingResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class DemoController {

    @GetMapping("/greeting")
    public GreetingResponse getGreetingMessage() {
        return new GreetingResponse("Welcome to most fantastic api ever built.", "success");
    }

}
