package com.amazonaws.services.p010s3.model;

import java.io.Serializable;
import java.util.Date;
import p067e.p068a.p089u.p090a.p091d.ObjectExpirationResult;
import p067e.p068a.p089u.p090a.p091d.S3RequesterChargedResult;
import p067e.p068a.p089u.p090a.p091d.SSEResultBase;

/* renamed from: com.amazonaws.services.s3.model.CompleteMultipartUploadResult */
/* loaded from: classes.dex */
public class CompleteMultipartUploadResult extends SSEResultBase implements ObjectExpirationResult, S3RequesterChargedResult, Serializable {
    public String bucketName;
    public String eTag;
    public Date expirationTime;
    public String expirationTimeRuleId;
    public boolean isRequesterCharged;
    public String key;
    public String location;
    public String versionId;

    public String getBucketName() {
        return this.bucketName;
    }

    public String getETag() {
        return this.eTag;
    }

    public Date getExpirationTime() {
        return this.expirationTime;
    }

    public String getExpirationTimeRuleId() {
        return this.expirationTimeRuleId;
    }

    public String getKey() {
        return this.key;
    }

    public String getLocation() {
        return this.location;
    }

    public String getVersionId() {
        return this.versionId;
    }

    public boolean isRequesterCharged() {
        return this.isRequesterCharged;
    }

    public void setBucketName(String str) {
        this.bucketName = str;
    }

    public void setETag(String str) {
        this.eTag = str;
    }

    @Override // p067e.p068a.p089u.p090a.p091d.ObjectExpirationResult
    public void setExpirationTime(Date date) {
        this.expirationTime = date;
    }

    @Override // p067e.p068a.p089u.p090a.p091d.ObjectExpirationResult
    public void setExpirationTimeRuleId(String str) {
        this.expirationTimeRuleId = str;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    @Override // p067e.p068a.p089u.p090a.p091d.S3RequesterChargedResult
    public void setRequesterCharged(boolean z) {
        this.isRequesterCharged = z;
    }

    public void setVersionId(String str) {
        this.versionId = str;
    }
}
