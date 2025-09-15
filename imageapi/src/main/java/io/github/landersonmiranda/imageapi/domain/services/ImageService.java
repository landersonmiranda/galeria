package io.github.landersonmiranda.imageapi.domain.services;

import io.github.landersonmiranda.imageapi.domain.entities.Image;
import io.github.landersonmiranda.imageapi.domain.enums.ImageExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ImageService {
    Image save(Image image);

    Optional<Image> getImageById(UUID id);

    List<Image> search(ImageExtension extension, String query);

}
