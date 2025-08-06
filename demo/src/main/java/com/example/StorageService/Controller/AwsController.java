package com.example.StorageService.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.amazonaws.auth.policy.Resource;
import com.amazonaws.services.s3.model.S3ObjectInputStream;
import com.example.StorageService.Service.AmazonService;

@RestController
public class AwsController {

	@Autowired
	private AmazonService amazonService;

	@PostMapping("/upload")
	public ResponseEntity<String> uploadFileInStorage(@RequestParam("file") MultipartFile multipartFile) {
		amazonService.uploadFile(multipartFile.getOriginalFilename(), multipartFile);
		return ResponseEntity.ok("File Uploaded Successfully");

	}
@GetMapping("/{fileName}")
	public ResponseEntity<?> downloadFileFromStorage(@PathVariable String fileName) {
		S3ObjectInputStream downloadedFile = amazonService.downloadFile(fileName);
		InputStreamResource resource = new InputStreamResource(downloadedFile);
		return ResponseEntity.ok().
				header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + fileName)
				.body(resource);
	}

}
