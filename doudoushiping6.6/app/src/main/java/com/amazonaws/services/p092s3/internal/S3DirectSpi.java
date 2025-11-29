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

/* renamed from: com.amazonaws.services.s3.internal.S3DirectSpi */
/* loaded from: classes2.dex */
public interface S3DirectSpi {
    /* renamed from: a */
    CompleteMultipartUploadResult mo63281a(CompleteMultipartUploadRequest completeMultipartUploadRequest);

    /* renamed from: a */
    CopyPartResult mo63280a(CopyPartRequest copyPartRequest);

    /* renamed from: a */
    InitiateMultipartUploadResult mo63277a(InitiateMultipartUploadRequest initiateMultipartUploadRequest);

    /* renamed from: a */
    ObjectMetadata mo63278a(GetObjectRequest getObjectRequest, File file);

    /* renamed from: a */
    PutObjectResult mo63276a(PutObjectRequest putObjectRequest);

    /* renamed from: a */
    S3Object mo63279a(GetObjectRequest getObjectRequest);

    /* renamed from: a */
    UploadPartResult mo63275a(UploadPartRequest uploadPartRequest);

    /* renamed from: a */
    void mo63282a(AbortMultipartUploadRequest abortMultipartUploadRequest);
}
