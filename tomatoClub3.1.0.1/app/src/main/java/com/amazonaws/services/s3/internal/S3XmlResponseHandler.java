package com.amazonaws.services.s3.internal;

import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.http.HttpResponse;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.transform.Unmarshaller;
import java.io.InputStream;

/* loaded from: classes.dex */
public class S3XmlResponseHandler<T> extends AbstractS3ResponseHandler<T> {
    private static final Log d = LogFactory.a("com.amazonaws.request");
    private Unmarshaller<T, InputStream> c;

    public S3XmlResponseHandler(Unmarshaller<T, InputStream> unmarshaller) {
        this.c = unmarshaller;
    }

    @Override // com.amazonaws.http.HttpResponseHandler
    public AmazonWebServiceResponse<T> a(HttpResponse httpResponse) throws Exception {
        AmazonWebServiceResponse<T> b = b(httpResponse);
        httpResponse.b();
        if (this.c != null) {
            d.e("Beginning to parse service response XML");
            T a = this.c.a(httpResponse.a());
            d.e("Done parsing service response XML");
            b.a((AmazonWebServiceResponse<T>) a);
        }
        return b;
    }
}
