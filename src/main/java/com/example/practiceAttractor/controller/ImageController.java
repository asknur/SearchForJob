package com.example.practiceAttractor.controller;

import com.example.practiceAttractor.dto.ImageDto;
import com.example.practiceAttractor.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/images")
@RequiredArgsConstructor
public class ImageController {

    private final FileService fileService;

    @PostMapping("/upload")
    public HttpStatus uploadImage(MultipartFile file) {
        fileService.upload(file);
        return HttpStatus.OK;
    }

    @GetMapping("{filename}")
    public ResponseEntity<?> download(@PathVariable String filename) {
        return fileService.download(filename);
    }

}
