package com.demo.domainone;

import java.util.UUID;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.appshared.DomainTwoPort;
import com.demo.appshared.NewMovieEvent;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/domain-1")
@AllArgsConstructor
public class DomainOneController {

    private final ApplicationEventPublisher eventPublisher;
    private final DomainTwoPort domainTwoPort;

    @GetMapping("/ping")
    public String ping() {

        log.info("publishing new movie event");
        eventPublisher.publishEvent(new NewMovieEvent(UUID.randomUUID(), "spider man BND", "fantasy"));

        log.info("requesting info from domain-2");
        String moviesByGenre = domainTwoPort.getMoviesByGenre("fantasy");
        log.info("info from domain-2: {}", moviesByGenre);

        return "pong";
    }

}
