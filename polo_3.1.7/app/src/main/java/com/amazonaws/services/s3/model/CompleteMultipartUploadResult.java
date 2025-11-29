package com.amazonaws.services.s3.model;

import e.a.u.a.d.a0;
import e.a.u.a.d.i;
import e.a.u.a.d.v;
import java.io.Serializable;
import java.util.Date;

/* loaded from: classes.dex */
public class CompleteMultipartUploadResult extends a0 implements i, v, Serializable {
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

    @Override // e.a.u.a.d.i
    public void setExpirationTime(Date date) {
        this.expirationTime = date;
    }

    @Override // e.a.u.a.d.i
    public void setExpirationTimeRuleId(String str) {
        this.expirationTimeRuleId = str;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    @Override // e.a.u.a.d.v
    public void setRequesterCharged(boolean z) {
        this.isRequesterCharged = z;
    }

    public void setVersionId(String str) {
        this.versionId = str;
    }
}
