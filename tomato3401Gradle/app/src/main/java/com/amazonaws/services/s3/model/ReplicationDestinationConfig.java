package com.amazonaws.services.s3.model;

/* loaded from: classes2.dex */
public class ReplicationDestinationConfig {
    public void setStorageClass(String str) {
    }

    public void setBucketARN(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Bucket name cannot be null");
        }
    }
}
