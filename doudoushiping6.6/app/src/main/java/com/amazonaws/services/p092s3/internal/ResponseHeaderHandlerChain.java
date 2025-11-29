package com.amazonaws.services.p092s3.internal;

import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.http.HttpResponse;
import com.amazonaws.transform.Unmarshaller;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.amazonaws.services.s3.internal.ResponseHeaderHandlerChain */
/* loaded from: classes2.dex */
public class ResponseHeaderHandlerChain<T> extends S3XmlResponseHandler<T> {

    /* renamed from: a */
    private final List<HeaderHandler<T>> f8419a;

    public ResponseHeaderHandlerChain(Unmarshaller<T, InputStream> unmarshaller, HeaderHandler<T>... headerHandlerArr) {
        super(unmarshaller);
        this.f8419a = Arrays.asList(headerHandlerArr);
    }

    @Override // com.amazonaws.services.p092s3.internal.S3XmlResponseHandler
    /* renamed from: c */
    public AmazonWebServiceResponse<T> mo62299b(HttpResponse httpResponse) throws Exception {
        AmazonWebServiceResponse<T> c = super.mo62299b(httpResponse);
        T a = c.m66404a();
        if (a != null) {
            for (HeaderHandler<T> headerHandler : this.f8419a) {
                headerHandler.mo63236a(a, httpResponse);
            }
        }
        return c;
    }
}
