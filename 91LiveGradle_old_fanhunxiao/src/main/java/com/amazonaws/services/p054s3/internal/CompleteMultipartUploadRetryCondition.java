package com.amazonaws.services.p054s3.internal;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.retry.RetryPolicy;
import com.amazonaws.services.p054s3.model.AmazonS3Exception;

/* renamed from: com.amazonaws.services.s3.internal.CompleteMultipartUploadRetryCondition */
public class CompleteMultipartUploadRetryCondition implements RetryPolicy.RetryCondition {
    private final int maxCompleteMultipartUploadRetries;

    public CompleteMultipartUploadRetryCondition() {
        this(3);
    }

    CompleteMultipartUploadRetryCondition(int i) {
        this.maxCompleteMultipartUploadRetries = i;
    }

    @Override // com.amazonaws.retry.RetryPolicy.RetryCondition
    public boolean shouldRetry(AmazonWebServiceRequest amazonWebServiceRequest, AmazonClientException amazonClientException, int i) {
        if (!(amazonClientException instanceof AmazonS3Exception) || !test((AmazonS3Exception) amazonClientException) || i >= this.maxCompleteMultipartUploadRetries) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean test(AmazonS3Exception amazonS3Exception) {
        if (amazonS3Exception == null || amazonS3Exception.getErrorCode() == null || amazonS3Exception.getErrorMessage() == null || !amazonS3Exception.getErrorCode().contains("InternalError") || !amazonS3Exception.getErrorMessage().contains("Please try again.")) {
            return false;
        }
        return true;
    }
}
