package com.demo.domaintwo;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.demo.appshared.NewMovieEvent;
import com.demo.domaintwo.repository.MovieLibraryRepo;
import com.demo.domaintwo.repository.ProcessedEventsRepo;

@ExtendWith(MockitoExtension.class)
public class DomainTwoEventListenersTest {

    @Mock
    MovieLibraryRepo movieLibraryRepo;

    @Mock
    ProcessedEventsRepo processedEventsRepo;

    @InjectMocks
    DomainTwoEventListeners domainTwoEventListeners;

    @Test
    public void test_onNewMovie_idempotency() {
        UUID uuid = UUID.randomUUID();
        var newMovieEvent = new NewMovieEvent(uuid, "test1", "test1");

        when(processedEventsRepo.existsById(uuid)).thenReturn(false).thenReturn(true);

        // listener called multiple times with same events having same event id
        domainTwoEventListeners.onNewMovie(newMovieEvent);
        domainTwoEventListeners.onNewMovie(newMovieEvent);
        domainTwoEventListeners.onNewMovie(newMovieEvent);

        verify(processedEventsRepo, times(1)).save(any());
        verify(movieLibraryRepo, times(1)).save(any());

    }
}
