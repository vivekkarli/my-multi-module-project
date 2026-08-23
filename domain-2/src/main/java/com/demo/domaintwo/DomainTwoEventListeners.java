package com.demo.domaintwo;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.demo.appshared.NewMovieEvent;
import com.demo.appshared.ProcessedEvents;
import com.demo.domaintwo.entity.MovieLibrary;
import com.demo.domaintwo.repository.MovieLibraryRepo;
import com.demo.domaintwo.repository.ProcessedEventsRepo;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@AllArgsConstructor
public class DomainTwoEventListeners {

    private final MovieLibraryRepo movieLibraryRepo;
    private final ProcessedEventsRepo processedEventsRepo;

    @Transactional
    @EventListener
    public void onNewMovie(NewMovieEvent newMovieEvent) {
        log.info("received new movie event. Event id: {}", newMovieEvent.eventId());

        if (processedEventsRepo.existsById(newMovieEvent.eventId())) {
            log.info("Event with event id {} already processed", newMovieEvent.eventId());
            return;
        }
        processedEventsRepo
                .save(new ProcessedEvents(newMovieEvent.eventId(), newMovieEvent.getClass().getSimpleName()));

        // throw new RuntimeException("simulating exception");
        log.info("adding new movie into library");
        movieLibraryRepo.save(new MovieLibrary(newMovieEvent.movieTitle(), newMovieEvent.genre(), null, null));
    }

}
