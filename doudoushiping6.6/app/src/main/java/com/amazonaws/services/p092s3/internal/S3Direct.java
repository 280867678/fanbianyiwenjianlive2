package com.amazonaws.services.p092s3.internal;

import com.amazonaws.services.p092s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.p092s3.model.CopyPartRequest;
import com.amazonaws.services.p092s3.model.CopyPartResult;
import com.amazonaws.services.p092s3.model.GetObjectRequest;
import com.amazonaws.services.p092s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.InitiateMultipartUploadResult;
import com.amazonaws.services.p092s3.model.ObjectMetadata;
import com.amazonaws.services.p092s3.model.PutObjectRequest;
import com.amazonaws.services.p092s3.model.PutObjectResult;
import com.amazonaws.services.p092s3.model.S3Object;
import com.amazonaws.services.p092s3.model.UploadPartRequest;
import com.amazonaws.services.p092s3.model.UploadPartResult;
import java.io.File;

/* renamed from: com.amazonaws.services.s3.internal.S3Direct */
/* loaded from: classes2.dex */
public abstract class S3Direct implements S3DirectSpi {
    @Override // com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public abstract CompleteMultipartUploadResult mo63281a(CompleteMultipartUploadRequest completeMultipartUploadRequest);

    @Override // com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public abstract CopyPartResult mo63280a(CopyPartRequest copyPartRequest);

    @Override // com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public abstract InitiateMultipartUploadResult mo63277a(InitiateMultipartUploadRequest initiateMultipartUploadRequest);

    @Override // com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public abstract ObjectMetadata mo63278a(GetObjectRequest getObjectRequest, File file);

    @Override // com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public abstract PutObjectResult mo63276a(PutObjectRequest putObjectRequest);

    @Override // com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public abstract S3Object mo63279a(GetObjectRequest getObjectRequest);

    @Override // com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public abstract UploadPartResult mo63275a(UploadPartRequest uploadPartRequest);

    @Override // com.amazonaws.services.p092s3.internal.S3DirectSpi
    /* renamed from: a */
    public abstract void mo63282a(AbortMultipartUploadRequest abortMultipartUploadRequest);
}
