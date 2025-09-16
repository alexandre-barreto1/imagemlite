package com.imagemlite.domain.service;

import java.util.List;
import java.util.Optional;

import com.imagemlite.domain.entity.Image;
import com.imagemlite.domain.enums.ImageExtension;

public interface ImageService {

    Image saveImage(Image image);
    
    Optional<Image> getImageById(String id);

    List<Image> search(ImageExtension extension, String query);
}
