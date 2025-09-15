package io.github.landersonmiranda.imageapi.application.images;

import io.github.landersonmiranda.imageapi.domain.entities.Image;
import io.github.landersonmiranda.imageapi.domain.enums.ImageExtension;
import io.github.landersonmiranda.imageapi.domain.services.ImageService;
import io.github.landersonmiranda.imageapi.infra.repositories.ImageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class ImageServiceImpl implements ImageService {

    private final ImageRepository repository;
    @Override
    @Transactional
    public Image save(Image image){
        return repository.save(image);
    }

    @Override
    public Optional<Image> getImageById(UUID id) {
        return repository.findById(id);
    }

    @Override
    public List<Image> search(ImageExtension extension, String query) {
        return repository.findByExtensionAndNameOrTagsLike(extension, query);
    }
}
