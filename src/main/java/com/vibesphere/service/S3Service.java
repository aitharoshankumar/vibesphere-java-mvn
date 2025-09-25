package com.vibesphere.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.model.*;

import java.io.InputStream;
import java.util.UUID;

@Service
public class S3Service {
    private final S3Client s3;
    @Value("${aws.s3.bucket}")
    private String bucket;

    public S3Service(S3Client s3) { this.s3 = s3; }

    public String uploadFile(String pathPrefix, String originalFilename, InputStream data, long length, String contentType) {
        String key = pathPrefix + "/" + UUID.randomUUID() + "-" + originalFilename.replaceAll("\\s+","_");
        PutObjectRequest req = PutObjectRequest.builder()
                .bucket(bucket)
                .key(key)
                .contentType(contentType)
                .acl(ObjectCannedACL.PUBLIC_READ)
                .build();
        s3.putObject(req, RequestBody.fromInputStream(data, length));
        return s3.utilities().getUrl(b -> b.bucket(bucket).key(key)).toExternalForm();
    }

    public void delete(String key) {
        s3.deleteObject(DeleteObjectRequest.builder().bucket(bucket).key(key).build());
    }
}
