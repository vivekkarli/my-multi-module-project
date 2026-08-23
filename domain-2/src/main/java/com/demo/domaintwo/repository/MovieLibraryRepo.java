package com.demo.domaintwo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.domaintwo.entity.MovieLibrary;

public interface MovieLibraryRepo extends JpaRepository<MovieLibrary, String> {

    List<MovieLibrary> findByGenre(String genre);

}
