package com.imagemlite.infra.repository.specs;

import org.springframework.data.jpa.domain.Specification;

import com.imagemlite.domain.entity.Image;
import com.imagemlite.domain.enums.ImageExtension;

public class ImageSpecs {
    
    public static Specification<Image> extensionEqual(ImageExtension extension) {
        return (root, query, cb) -> cb.equal(root.get("extension"), extension);
    }

    public static Specification<Image> nameLike(String name) {
        return (root, q, cb) -> cb.like(cb.upper(root.get("name")), "%" + name.toUpperCase() + "%");
    }

    public static Specification<Image> tagsLike(String tags) {
        return (root, q, cb) -> cb.like(cb.upper(root.get("tags")), "%" + tags.toUpperCase() + "%");
    }
}
