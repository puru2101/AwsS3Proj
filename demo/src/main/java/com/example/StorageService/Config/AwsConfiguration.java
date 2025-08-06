package com.example.StorageService.Config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;

@Configuration
public class AwsConfiguration {

	@Value("${cloud.aws.region.static}")
	private String bucketZone;

 
    private String accessKey;


    private String secretKey;
	

	@Bean
	public AmazonS3 amazonS3() {
		BasicAWSCredentials credentials = new BasicAWSCredentials(accessKey, secretKey);

	    return AmazonS3ClientBuilder.standard()
	            .withRegion(bucketZone)
	            .withCredentials(new AWSStaticCredentialsProvider(credentials))
	            .build();
	}

}
