package com.amazonaws.services.p010s3.model;

import java.io.File;
import java.io.InputStream;
import java.io.Serializable;
import p067e.p068a.p070k.ProgressListener;
import p067e.p068a.p089u.p090a.p093f.AbstractC3946i;
import p067e.p068a.p089u.p090a.p093f.SSECustomerKey;

/* renamed from: com.amazonaws.services.s3.model.PutObjectRequest */
/* loaded from: classes.dex */
public class PutObjectRequest extends AbstractPutObjectRequest implements Serializable {
    public boolean isRequesterPays;

    public PutObjectRequest(String str, String str2, File file) {
        super(str, str2, file);
    }

    public boolean isRequesterPays() {
        return this.isRequesterPays;
    }

    public void setRequesterPays(boolean z) {
        this.isRequesterPays = z;
    }

    public PutObjectRequest withRequesterPays(boolean z) {
        setRequesterPays(z);
        return this;
    }

    public PutObjectRequest(String str, String str2, String str3) {
        super(str, str2, str3);
    }

    @Override // com.amazonaws.services.p010s3.model.AbstractPutObjectRequest
    public PutObjectRequest withAccessControlList(AccessControlList accessControlList) {
        return (PutObjectRequest) super.withAccessControlList(accessControlList);
    }

    @Override // com.amazonaws.services.p010s3.model.AbstractPutObjectRequest
    public PutObjectRequest withBucketName(String str) {
        return (PutObjectRequest) super.withBucketName(str);
    }

    @Override // com.amazonaws.services.p010s3.model.AbstractPutObjectRequest
    public PutObjectRequest withCannedAcl(CannedAccessControlList cannedAccessControlList) {
        return (PutObjectRequest) super.withCannedAcl(cannedAccessControlList);
    }

    @Override // com.amazonaws.services.p010s3.model.AbstractPutObjectRequest
    public PutObjectRequest withFile(File file) {
        return (PutObjectRequest) super.withFile(file);
    }

    @Override // p067e.p068a.AmazonWebServiceRequest
    public PutObjectRequest withGeneralProgressListener(ProgressListener bVar) {
        return (PutObjectRequest) super.withGeneralProgressListener(bVar);
    }

    @Override // com.amazonaws.services.p010s3.model.AbstractPutObjectRequest
    public PutObjectRequest withInputStream(InputStream inputStream) {
        return (PutObjectRequest) super.withInputStream(inputStream);
    }

    @Override // com.amazonaws.services.p010s3.model.AbstractPutObjectRequest
    public PutObjectRequest withKey(String str) {
        return (PutObjectRequest) super.withKey(str);
    }

    @Override // com.amazonaws.services.p010s3.model.AbstractPutObjectRequest
    public PutObjectRequest withMetadata(ObjectMetadata objectMetadata) {
        return (PutObjectRequest) super.withMetadata(objectMetadata);
    }

    @Override // com.amazonaws.services.p010s3.model.AbstractPutObjectRequest
    @Deprecated
    public PutObjectRequest withProgressListener(AbstractC3946i iVar) {
        return (PutObjectRequest) super.withProgressListener(iVar);
    }

    @Override // com.amazonaws.services.p010s3.model.AbstractPutObjectRequest
    public PutObjectRequest withRedirectLocation(String str) {
        return (PutObjectRequest) super.withRedirectLocation(str);
    }

    @Override // com.amazonaws.services.p010s3.model.AbstractPutObjectRequest
    public PutObjectRequest withSSEAwsKeyManagementParams(SSEAwsKeyManagementParams sSEAwsKeyManagementParams) {
        return (PutObjectRequest) super.withSSEAwsKeyManagementParams(sSEAwsKeyManagementParams);
    }

    @Override // com.amazonaws.services.p010s3.model.AbstractPutObjectRequest
    public PutObjectRequest withSSECustomerKey(SSECustomerKey oVar) {
        return (PutObjectRequest) super.withSSECustomerKey(oVar);
    }

    @Override // com.amazonaws.services.p010s3.model.AbstractPutObjectRequest
    public PutObjectRequest withTagging(ObjectTagging objectTagging) {
        super.setTagging(objectTagging);
        return this;
    }

    public PutObjectRequest(String str, String str2, InputStream inputStream, ObjectMetadata objectMetadata) {
        super(str, str2, inputStream, objectMetadata);
    }

    @Override // com.amazonaws.services.p010s3.model.AbstractPutObjectRequest
    public PutObjectRequest withStorageClass(String str) {
        return (PutObjectRequest) super.withStorageClass(str);
    }

    @Override // com.amazonaws.services.p010s3.model.AbstractPutObjectRequest, p067e.p068a.AmazonWebServiceRequest
    public PutObjectRequest clone() {
        return (PutObjectRequest) copyPutObjectBaseTo((PutObjectRequest) super.clone());
    }

    @Override // com.amazonaws.services.p010s3.model.AbstractPutObjectRequest
    public PutObjectRequest withStorageClass(StorageClass storageClass) {
        return (PutObjectRequest) super.withStorageClass(storageClass);
    }
}
