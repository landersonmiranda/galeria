package io.github.landersonmiranda.imageapi.infra.repositories;


import io.github.landersonmiranda.imageapi.domain.entities.Image;
import io.github.landersonmiranda.imageapi.domain.enums.ImageExtension;
import io.github.landersonmiranda.imageapi.infra.repositories.specs.ImageSpecs;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.UUID;

import static io.github.landersonmiranda.imageapi.infra.repositories.specs.ImageSpecs.nameLike;
import static io.github.landersonmiranda.imageapi.infra.repositories.specs.ImageSpecs.tagsLike;

public interface ImageRepository extends JpaRepository<Image, UUID>, JpaSpecificationExecutor<Image> {

    default List<Image> findByExtensionAndNameOrTagsLike(ImageExtension extension, String query){
        //select * from image where 1 = 1
        // Specification<Image> conjunction = (root, q, criteriaBuilder) -> criteriaBuilder.conjunction();
       // Specification<Image> spec = Specification.where(conjunction);

        Specification<Image> spec = Specification.unrestricted();


        if(extension != null){
            //and extension = 'gif'

            spec = spec.and(ImageSpecs.extensionEqual(extension));
        }
        if(StringUtils.hasText(query)){
            //and (name like 'query' or taks like 'query')

            spec = spec.and(Specification.anyOf(nameLike(query), tagsLike(query)));
        }


        return findAll(spec);
    }
}
