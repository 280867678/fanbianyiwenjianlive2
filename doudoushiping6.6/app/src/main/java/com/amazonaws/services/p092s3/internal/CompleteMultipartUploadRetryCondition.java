package com.amazonaws.services.p092s3.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.retry.RetryPolicy;
import com.amazonaws.services.p092s3.model.AmazonS3Exception;

/* renamed from: com.amazonaws.services.s3.internal.CompleteMultipartUploadRetryCondition */
/* loaded from: classes2.dex */
public class CompleteMultipartUploadRetryCondition implements RetryPolicy.RetryCondition {

    /* renamed from: b */
    private static final int f8344b = 3;

    /* renamed from: c */
    private static final String f8345c = "InternalError";

    /* renamed from: d */
    private static final String f8346d = "Please try again.";

    /* renamed from: e */
    private final int f8347e;

    public CompleteMultipartUploadRetryCondition() {
        this(3);
    }

    CompleteMultipartUploadRetryCondition(int i) {
        this.f8347e = i;
    }

    @Override // com.amazonaws.retry.RetryPolicy.RetryCondition
    /* renamed from: a */
    public boolean mo63331a(AmazonWebServiceRequest amazonWebServiceRequest, AmazonClientException amazonClientException, int i) {
        return (amazonClientException instanceof AmazonS3Exception) && m63330a((AmazonS3Exception) amazonClientException) && i < this.f8347e;
    }

    /* renamed from: a */
    boolean m63330a(AmazonS3Exception amazonS3Exception) {
        return (amazonS3Exception == null || amazonS3Exception.getErrorCode() == null || amazonS3Exception.getErrorMessage() == null || !amazonS3Exception.getErrorCode().contains(f8345c) || !amazonS3Exception.getErrorMessage().contains(f8346d)) ? false : true;
    }
}
