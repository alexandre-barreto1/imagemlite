package com.imagemlite.application.images;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.imagemlite.domain.entity.Image;
import com.imagemlite.domain.enums.ImageExtension;
import com.imagemlite.domain.service.ImageService;
import com.imagemlite.infra.repository.ImageRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ImageServiceImpl implements ImageService {

    private final ImageRepository imageRepository;

    @Override
    @Transactional
    public Image saveImage(Image image) {
        return imageRepository.save(image);
    }

    @Override
    public Optional<Image> getImageById(String id) {
        return imageRepository.findById(id);
    }

    @Override
    public List<Image> search(ImageExtension extension, String query) {
        return imageRepository.findbyExtensionAndNameOrTagsLike(extension, query);
    }
    
}
