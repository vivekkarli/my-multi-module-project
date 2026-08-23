package com.demo.domaintwo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/domain-2")
public class DomainTwoController {

    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }

}
