package com.amazonaws.services.s3.model;

import e.a.b;
import e.a.u.a.f.f;
import e.a.u.a.f.i;
import e.a.u.a.f.l;
import e.a.u.a.f.o;
import e.a.u.a.f.p;
import java.io.File;
import java.io.InputStream;
import java.io.Serializable;

/* loaded from: classes.dex */
public class UploadPartRequest extends b implements p, l, Serializable {
    public static final long serialVersionUID = 1;
    public String bucketName;
    public File file;
    public long fileOffset;
    public int id;
    public transient InputStream inputStream;
    public boolean isLastPart;
    public boolean isRequesterPays;
    public String key;
    public int mainUploadId;
    public String md5Digest;
    public ObjectMetadata objectMetadata;
    public int partNumber;
    public long partSize;
    public o sseCustomerKey;
    public String uploadId;

    public String getBucketName() {
        return this.bucketName;
    }

    public File getFile() {
        return this.file;
    }

    public long getFileOffset() {
        return this.fileOffset;
    }

    public int getId() {
        return this.id;
    }

    public InputStream getInputStream() {
        return this.inputStream;
    }

    public String getKey() {
        return this.key;
    }

    public int getMainUploadId() {
        return this.mainUploadId;
    }

    public String getMd5Digest() {
        return this.md5Digest;
    }

    public ObjectMetadata getObjectMetadata() {
        return this.objectMetadata;
    }

    public int getPartNumber() {
        return this.partNumber;
    }

    public long getPartSize() {
        return this.partSize;
    }

    @Deprecated
    public i getProgressListener() {
        e.a.k.b generalProgressListener = getGeneralProgressListener();
        if (generalProgressListener instanceof f) {
            return ((f) generalProgressListener).a();
        }
        return null;
    }

    public o getSSECustomerKey() {
        return this.sseCustomerKey;
    }

    public String getUploadId() {
        return this.uploadId;
    }

    public boolean isLastPart() {
        return this.isLastPart;
    }

    public boolean isRequesterPays() {
        return this.isRequesterPays;
    }

    public void setBucketName(String str) {
        this.bucketName = str;
    }

    public void setFile(File file) {
        this.file = file;
    }

    public void setFileOffset(long j) {
        this.fileOffset = j;
    }

    public void setId(int i2) {
        this.id = i2;
    }

    public void setInputStream(InputStream inputStream) {
        this.inputStream = inputStream;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setLastPart(boolean z) {
        this.isLastPart = z;
    }

    public void setMainUploadId(int i2) {
        this.mainUploadId = i2;
    }

    public void setMd5Digest(String str) {
        this.md5Digest = str;
    }

    public void setObjectMetadata(ObjectMetadata objectMetadata) {
        this.objectMetadata = objectMetadata;
    }

    public void setPartNumber(int i2) {
        this.partNumber = i2;
    }

    public void setPartSize(long j) {
        this.partSize = j;
    }

    @Deprecated
    public void setProgressListener(i iVar) {
        setGeneralProgressListener(new f(iVar));
    }

    public void setRequesterPays(boolean z) {
        this.isRequesterPays = z;
    }

    public void setSSECustomerKey(o oVar) {
        this.sseCustomerKey = oVar;
    }

    public void setUploadId(String str) {
        this.uploadId = str;
    }

    public UploadPartRequest withBucketName(String str) {
        this.bucketName = str;
        return this;
    }

    public UploadPartRequest withFile(File file) {
        setFile(file);
        return this;
    }

    public UploadPartRequest withFileOffset(long j) {
        setFileOffset(j);
        return this;
    }

    public UploadPartRequest withId(int i2) {
        this.id = i2;
        return this;
    }

    public UploadPartRequest withInputStream(InputStream inputStream) {
        setInputStream(inputStream);
        return this;
    }

    public UploadPartRequest withKey(String str) {
        this.key = str;
        return this;
    }

    public UploadPartRequest withLastPart(boolean z) {
        setLastPart(z);
        return this;
    }

    public UploadPartRequest withMD5Digest(String str) {
        this.md5Digest = str;
        return this;
    }

    public UploadPartRequest withMainUploadId(int i2) {
        this.mainUploadId = i2;
        return this;
    }

    public UploadPartRequest withObjectMetadata(ObjectMetadata objectMetadata) {
        setObjectMetadata(objectMetadata);
        return this;
    }

    public UploadPartRequest withPartNumber(int i2) {
        this.partNumber = i2;
        return this;
    }

    public UploadPartRequest withPartSize(long j) {
        this.partSize = j;
        return this;
    }

    @Deprecated
    public UploadPartRequest withProgressListener(i iVar) {
        setProgressListener(iVar);
        return this;
    }

    public UploadPartRequest withRequesterPays(boolean z) {
        setRequesterPays(z);
        return this;
    }

    public UploadPartRequest withSSECustomerKey(o oVar) {
        setSSECustomerKey(oVar);
        return this;
    }

    public UploadPartRequest withUploadId(String str) {
        this.uploadId = str;
        return this;
    }
}
