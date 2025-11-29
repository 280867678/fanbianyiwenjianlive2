package com.amazonaws.services.p092s3.model.transform;

import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.http.HttpResponse;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.services.p092s3.internal.AbstractS3ResponseHandler;
import com.amazonaws.services.p092s3.model.HeadBucketResult;

/* renamed from: com.amazonaws.services.s3.model.transform.HeadBucketResultHandler */
/* loaded from: classes2.dex */
public class HeadBucketResultHandler extends AbstractS3ResponseHandler<HeadBucketResult> {
    /* renamed from: c */
    public AmazonWebServiceResponse<HeadBucketResult> mo62299b(HttpResponse httpResponse) throws Exception {
        AmazonWebServiceResponse<HeadBucketResult> amazonWebServiceResponse = new AmazonWebServiceResponse<>();
        HeadBucketResult headBucketResult = new HeadBucketResult();
        headBucketResult.m62885a(httpResponse.m65963a().get(Headers.f8271aj));
        amazonWebServiceResponse.m66402a((AmazonWebServiceResponse<HeadBucketResult>) headBucketResult);
        return amazonWebServiceResponse;
    }
}
