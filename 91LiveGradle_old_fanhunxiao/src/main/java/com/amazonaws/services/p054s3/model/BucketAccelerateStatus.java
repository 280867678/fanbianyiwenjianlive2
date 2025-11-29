package com.amazonaws.services.p054s3.model;

/* renamed from: com.amazonaws.services.s3.model.BucketAccelerateStatus */
public enum BucketAccelerateStatus {
    Enabled("Enabled"),
    Suspended(BucketVersioningConfiguration.SUSPENDED);
    
    private final String accelerateStatus;

    public static BucketAccelerateStatus fromValue(String str) throws IllegalArgumentException {
        BucketAccelerateStatus[] values = values();
        for (BucketAccelerateStatus bucketAccelerateStatus : values) {
            if (bucketAccelerateStatus.toString().equals(str)) {
                return bucketAccelerateStatus;
            }
        }
        throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
    }

    private BucketAccelerateStatus(String str) {
        this.accelerateStatus = str;
    }

    public String toString() {
        return this.accelerateStatus;
    }
}
