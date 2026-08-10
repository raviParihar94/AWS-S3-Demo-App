package com.beelive.s3.controller;

import com.beelive.s3.service.AWS_S3_Service;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;


@RestController
@RequestMapping("/api/s3/v1")
public class S3Controller {

    private AWS_S3_Service s3Service;

    public S3Controller (AWS_S3_Service s3Service){
        this.s3Service =s3Service;
    }

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile( @RequestParam("file") MultipartFile file) throws IOException {
            s3Service.uploadFile(file);
            return ResponseEntity.ok("File uploaded successfully !");

    }

    @GetMapping("/downloadFile/{fileName}")
    public ResponseEntity<byte[]> downloadFile(@PathVariable String fileName){
       byte[] file= s3Service.downloadFile(fileName);
       return ResponseEntity.ok()
               .header(HttpHeaders.CONTENT_DISPOSITION,"attachment")
               .body(file);
    }

}
