package com.amazonaws.services.p092s3.internal;

import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.http.HttpResponse;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.services.p092s3.model.S3Object;
import com.amazonaws.services.p092s3.model.S3ObjectInputStream;

/* renamed from: com.amazonaws.services.s3.internal.S3ObjectResponseHandler */
/* loaded from: classes2.dex */
public class S3ObjectResponseHandler extends AbstractS3ResponseHandler<S3Object> {
    @Override // com.amazonaws.services.p092s3.internal.AbstractS3ResponseHandler, com.amazonaws.http.HttpResponseHandler
    /* renamed from: a */
    public boolean mo63266a() {
        return true;
    }

    /* renamed from: c */
    public AmazonWebServiceResponse<S3Object> mo62299b(HttpResponse httpResponse) throws Exception {
        S3Object s3Object = new S3Object();
        AmazonWebServiceResponse<S3Object> a = m63335a(httpResponse);
        if (httpResponse.m65963a().get(Headers.f8262aa) != null) {
            s3Object.setRedirectLocation(httpResponse.m65963a().get(Headers.f8262aa));
        }
        if (httpResponse.m65963a().get(Headers.f8268ag) != null) {
            s3Object.setRequesterCharged(true);
        }
        if (httpResponse.m65963a().get(Headers.f8276ao) != null) {
            s3Object.setTaggingCount(Integer.valueOf(Integer.parseInt(httpResponse.m65963a().get(Headers.f8276ao))));
        }
        m63334a(httpResponse, s3Object.getObjectMetadata());
        s3Object.setObjectContent(new S3ObjectInputStream(httpResponse.m65962b()));
        a.m66402a((AmazonWebServiceResponse<S3Object>) s3Object);
        return a;
    }
}
