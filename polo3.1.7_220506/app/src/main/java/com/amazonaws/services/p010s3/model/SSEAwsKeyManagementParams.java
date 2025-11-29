package com.amazonaws.services.p010s3.model;

import java.io.Serializable;

/* renamed from: com.amazonaws.services.s3.model.SSEAwsKeyManagementParams */
/* loaded from: classes.dex */
public class SSEAwsKeyManagementParams implements Serializable {
    public final String awsKmsKeyId;

    public SSEAwsKeyManagementParams() {
        this.awsKmsKeyId = null;
    }

    public String getAwsKmsKeyId() {
        return this.awsKmsKeyId;
    }

    public String getEncryption() {
        return SSEAlgorithm.KMS.getAlgorithm();
    }

    public SSEAwsKeyManagementParams(String str) {
        if (str == null || str.trim().isEmpty()) {
            throw new IllegalArgumentException("AWS Key Management System Key id cannot be null");
        }
        this.awsKmsKeyId = str;
    }
}
