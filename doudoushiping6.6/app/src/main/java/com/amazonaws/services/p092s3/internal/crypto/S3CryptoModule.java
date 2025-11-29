package com.amazonaws.services.p092s3.internal.crypto;

import com.amazonaws.services.p092s3.internal.crypto.MultipartUploadContext;
import com.amazonaws.services.p092s3.model.AbortMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.CompleteMultipartUploadResult;
import com.amazonaws.services.p092s3.model.CopyPartRequest;
import com.amazonaws.services.p092s3.model.CopyPartResult;
import com.amazonaws.services.p092s3.model.GetObjectRequest;
import com.amazonaws.services.p092s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.p092s3.model.InitiateMultipartUploadResult;
import com.amazonaws.services.p092s3.model.ObjectMetadata;
import com.amazonaws.services.p092s3.model.PutInstructionFileRequest;
import com.amazonaws.services.p092s3.model.PutObjectRequest;
import com.amazonaws.services.p092s3.model.PutObjectResult;
import com.amazonaws.services.p092s3.model.S3Object;
import com.amazonaws.services.p092s3.model.UploadObjectRequest;
import com.amazonaws.services.p092s3.model.UploadPartRequest;
import com.amazonaws.services.p092s3.model.UploadPartResult;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.S3CryptoModule */
/* loaded from: classes2.dex */
public abstract class S3CryptoModule<T extends MultipartUploadContext> {
    /* renamed from: a */
    public abstract CompleteMultipartUploadResult mo63052a(CompleteMultipartUploadRequest completeMultipartUploadRequest);

    /* renamed from: a */
    public abstract CopyPartResult mo63051a(CopyPartRequest copyPartRequest);

    /* renamed from: a */
    public abstract InitiateMultipartUploadResult mo63046a(InitiateMultipartUploadRequest initiateMultipartUploadRequest);

    /* renamed from: a */
    public abstract ObjectMetadata mo63020a(GetObjectRequest getObjectRequest, File file);

    /* renamed from: a */
    public abstract PutObjectResult mo63044a(PutInstructionFileRequest putInstructionFileRequest);

    /* renamed from: a */
    public abstract PutObjectResult mo63043a(PutObjectRequest putObjectRequest);

    /* renamed from: a */
    public abstract S3Object mo63021a(GetObjectRequest getObjectRequest);

    /* renamed from: a */
    public abstract UploadPartResult mo63038a(UploadPartRequest uploadPartRequest);

    /* renamed from: a */
    public abstract void mo63056a(AbortMultipartUploadRequest abortMultipartUploadRequest);

    /* renamed from: a */
    public abstract void mo63039a(UploadObjectRequest uploadObjectRequest, String str, OutputStream outputStream) throws IOException;
}
