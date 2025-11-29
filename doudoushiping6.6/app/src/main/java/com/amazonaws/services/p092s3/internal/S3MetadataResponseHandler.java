package com.amazonaws.services.p092s3.internal;

import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.http.HttpResponse;
import com.amazonaws.services.p092s3.model.ObjectMetadata;

/* renamed from: com.amazonaws.services.s3.internal.S3MetadataResponseHandler */
/* loaded from: classes2.dex */
public class S3MetadataResponseHandler extends AbstractS3ResponseHandler<ObjectMetadata> {
    /* renamed from: c */
    public AmazonWebServiceResponse<ObjectMetadata> mo62299b(HttpResponse httpResponse) throws Exception {
        ObjectMetadata objectMetadata = new ObjectMetadata();
        m63334a(httpResponse, objectMetadata);
        AmazonWebServiceResponse<ObjectMetadata> a = m63335a(httpResponse);
        a.m66402a((AmazonWebServiceResponse<ObjectMetadata>) objectMetadata);
        return a;
    }
}
