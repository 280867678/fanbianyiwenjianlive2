package com.amazonaws.auth.policy.resources;

import com.amazonaws.auth.policy.Resource;

public class S3BucketResource extends Resource {
    public S3BucketResource(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("arn:aws:s3:::");
        stringBuilder.append(str);
        super(stringBuilder.toString());
    }
}
