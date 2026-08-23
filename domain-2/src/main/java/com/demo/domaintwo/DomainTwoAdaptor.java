package com.demo.domaintwo;

import java.util.List;

import org.springframework.stereotype.Component;

import com.demo.appshared.DomainTwoPort;
import com.demo.domaintwo.entity.MovieLibrary;
import com.demo.domaintwo.repository.MovieLibraryRepo;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Component
public class DomainTwoAdaptor implements DomainTwoPort {

    private final MovieLibraryRepo movieLibraryRepo;

    @Override
    public String getMoviesByGenre(String genre) {
        List<MovieLibrary> moviesByGenre = movieLibraryRepo.findByGenre(genre);
        return moviesByGenre.toString();
    }

}
