package com.example.DGNL_001.service;

import com.example.DGNL_001.model.Artwork;
import org.springframework.data.domain.Page;

import java.util.Optional;

public interface ArtworkService {

    Page<Artwork> findPaginated(int page, int size);

    Artwork save(Artwork artwork);

    Optional<Artwork> findById(Long id);

    void deleteById(Long id);
}
