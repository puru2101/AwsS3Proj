package com.example.StorageService.Service;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.S3ObjectInputStream;

import lombok.RequiredArgsConstructor;

@Service
public class AmazonService {
	public AmazonService(AmazonS3 s3Client) {
		super();
		this.s3Client = s3Client;
	}

	private final AmazonS3 s3Client;
	
	@Value("${cloud.aws.s3.bucket}")
	public  String BucketName;

	public String uploadFile(String key, MultipartFile multiPartFile) {
		PutObjectRequest putObject = null;
		try {
			putObject = new PutObjectRequest(BucketName, key, multiPartFile.getInputStream(), null);
		} catch (IOException e) {
			e.printStackTrace();
		}
		s3Client.putObject(putObject);
		return "FileUploaded Successfully";
	}

	public S3ObjectInputStream downloadFile(String key) {
		S3Object s3DownloadedObject = s3Client.getObject(BucketName,key );
		return s3DownloadedObject.getObjectContent();

	}

	public String deleteFile(String key) {
		s3Client.deleteObject(BucketName, key);
		return String.format("File Deleted with key " + key);

	}

}
