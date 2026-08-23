package com.demo.appshared;

import java.util.UUID;

public record NewMovieEvent(UUID eventId, String movieTitle, String genre) {

}
