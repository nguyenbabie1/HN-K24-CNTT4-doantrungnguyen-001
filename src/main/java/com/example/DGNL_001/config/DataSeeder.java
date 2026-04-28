package com.example.DGNL_001.config;

import com.example.DGNL_001.model.Artwork;
import com.example.DGNL_001.repository.ArtworkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final ArtworkRepository artworkRepository;

    @Override
    public void run(String... args) {
        if (artworkRepository.count() > 0) {
            return;
        }

        List<Artwork> seedData = List.of(
                new Artwork(null, "mèo", "nguyen", LocalDate.of(1889, 6, 1)),
                new Artwork(null, "chó", "nguyen", LocalDate.of(1503, 1, 1)),
                new Artwork(null, "chó", "nguyen", LocalDate.of(1931, 4, 1)),
                new Artwork(null, "gà", "nguyen", LocalDate.of(1486, 1, 1)),
                new Artwork(null, "chó", "nguyen", LocalDate.of(1930, 1, 1)),
                new Artwork(null, "gà", "nguyen", LocalDate.of(1893, 1, 1)),
                new Artwork(null, "gián", "nguyen", LocalDate.of(1830, 1, 1)),
                new Artwork(null, "chó", "nguyen", LocalDate.of(1498, 1, 1)),
                new Artwork(null, "tiêủ tam", "nguyen", LocalDate.of(1916, 1, 1))
        );

        artworkRepository.saveAll(seedData);
    }
}
