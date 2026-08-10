package com.beelive.s3.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3AsyncClient;
import software.amazon.awssdk.services.s3.S3Client;


@Configuration
public class AWSS3Config {


    @Value("${cloud.asw.credential.asses-key}")
    private String s3AccessKey;

    @Value("${cloud.asw.credential.secret-key}")
    private String s3SecreteKey;

    @Value("${cloud.asw.region.static}")
    private String s3Region;

    @Bean
    public S3Client s3Client(){
        AwsBasicCredentials awsBasicCredentials = AwsBasicCredentials.create(s3SecreteKey,s3AccessKey);

         return  S3Client.builder()
                .region(Region.of(s3Region))
                .credentialsProvider(StaticCredentialsProvider.create(awsBasicCredentials))
                .build();


    }
}
