package com.example.practiceAttractor.service;

import lombok.SneakyThrows;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface FileService {
    @SneakyThrows
    String saveUploadedFile(MultipartFile file, String subDir);

    byte[] getDownloadedFile(String filename, String subDir) throws IOException;

    void upload(MultipartFile file);

    ResponseEntity<?> download(String filename);
}
