package com.example.DGNL_001.service.impl;

import com.example.DGNL_001.model.Artwork;
import com.example.DGNL_001.repository.ArtworkRepository;
import com.example.DGNL_001.service.ArtworkService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ArtworkServiceImpl implements ArtworkService {

    private final ArtworkRepository artworkRepository;

    @Override
    public Page<Artwork> findPaginated(int page, int size) {
        return artworkRepository.findAll(PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id")));
    }

    @Override
    public Artwork save(Artwork artwork) {
        return artworkRepository.save(artwork);
    }

    @Override
    public Optional<Artwork> findById(Long id) {
        return artworkRepository.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        artworkRepository.deleteById(id);
    }
}
