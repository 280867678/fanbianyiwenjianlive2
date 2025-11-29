package com.amazonaws.services.s3.model;

import e.a.b;
import e.a.u.a.f.g;
import e.a.u.a.f.q;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public class CompleteMultipartUploadRequest extends b implements Serializable {
    public String bucketName;
    public boolean isRequesterPays;
    public String key;
    public List<g> partETags;
    public String uploadId;

    public CompleteMultipartUploadRequest() {
        this.partETags = new ArrayList();
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public String getKey() {
        return this.key;
    }

    public List<g> getPartETags() {
        return this.partETags;
    }

    public String getUploadId() {
        return this.uploadId;
    }

    public boolean isRequesterPays() {
        return this.isRequesterPays;
    }

    public void setBucketName(String str) {
        this.bucketName = str;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setPartETags(List<g> list) {
        this.partETags = list;
    }

    public void setRequesterPays(boolean z) {
        this.isRequesterPays = z;
    }

    public void setUploadId(String str) {
        this.uploadId = str;
    }

    public CompleteMultipartUploadRequest withBucketName(String str) {
        this.bucketName = str;
        return this;
    }

    public CompleteMultipartUploadRequest withKey(String str) {
        this.key = str;
        return this;
    }

    public CompleteMultipartUploadRequest withPartETags(List<g> list) {
        setPartETags(list);
        return this;
    }

    public CompleteMultipartUploadRequest withRequesterPays(boolean z) {
        setRequesterPays(z);
        return this;
    }

    public CompleteMultipartUploadRequest withUploadId(String str) {
        this.uploadId = str;
        return this;
    }

    public CompleteMultipartUploadRequest withPartETags(q... qVarArr) {
        for (q qVar : qVarArr) {
            this.partETags.add(new g(qVar.a(), qVar.getETag()));
        }
        return this;
    }

    public CompleteMultipartUploadRequest(String str, String str2, String str3, List<g> list) {
        this.partETags = new ArrayList();
        this.bucketName = str;
        this.key = str2;
        this.uploadId = str3;
        this.partETags = list;
    }

    public CompleteMultipartUploadRequest withPartETags(Collection<q> collection) {
        for (q qVar : collection) {
            this.partETags.add(new g(qVar.a(), qVar.getETag()));
        }
        return this;
    }
}
