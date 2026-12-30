
package com.example.FoodService.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.MediaTypeFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@RestController
@RequestMapping("/api/foods")
public class FoodImageController {

    @Value("${app.upload.dir:uploads}")
    private String uploadDirectory;

    @Value("${app.public-base-url:http://localhost:8080}")
    private String publicBaseUrl;

    private static final Set<String> ALLOWED_TYPES = Set.of(
            "image/jpeg",
            "image/png",
            "image/webp"
    );

    @PostMapping(
            value = "/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<?> uploadImage(
            @RequestParam("file") MultipartFile file
    ) throws IOException {

        if (file == null || file.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Please choose an image."));
        }

        if (!ALLOWED_TYPES.contains(file.getContentType())) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Only JPG, PNG and WEBP images are allowed."));
        }

        if (file.getSize() > 5 * 1024 * 1024) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Image size must be 5 MB or less."));
        }

        String originalName = file.getOriginalFilename();
        String extension = "";

        if (originalName != null && originalName.contains(".")) {
            extension = originalName.substring(
                    originalName.lastIndexOf(".")
            ).toLowerCase();
        }

        if (!Set.of(".jpg", ".jpeg", ".png", ".webp").contains(extension)) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Invalid image extension."));
        }

        Path uploadPath = Path.of(uploadDirectory)
                .toAbsolutePath()
                .normalize();

        Files.createDirectories(uploadPath);

        String fileName = UUID.randomUUID() + extension;

        Path destination = uploadPath.resolve(fileName).normalize();

        if (!destination.startsWith(uploadPath)) {
            return ResponseEntity.badRequest().build();
        }

        Files.copy(file.getInputStream(), destination);

        String imageUrl = publicBaseUrl
                + "/api/foods/images/"
                + fileName;

        return ResponseEntity.ok(
                Map.of(
                        "message", "Image uploaded successfully",
                        "fileName", fileName,
                        "imageUrl", imageUrl
                )
        );
    }

    @GetMapping("/images/{fileName:.+}")
    public ResponseEntity<Resource> getImage(
            @PathVariable String fileName
    ) throws IOException {

        Path uploadPath = Path.of(uploadDirectory)
                .toAbsolutePath()
                .normalize();

        Path imagePath = uploadPath.resolve(fileName).normalize();

        if (!imagePath.startsWith(uploadPath)
                || !Files.exists(imagePath)
                || !Files.isRegularFile(imagePath)) {
            return ResponseEntity.notFound().build();
        }

        Resource resource = new UrlResource(imagePath.toUri());

        MediaType mediaType = MediaTypeFactory
                .getMediaType(resource)
                .orElse(MediaType.APPLICATION_OCTET_STREAM);

        return ResponseEntity.ok()
                .contentType(mediaType)
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=\"" + fileName + "\""
                )
                .body(resource);
    }
}
