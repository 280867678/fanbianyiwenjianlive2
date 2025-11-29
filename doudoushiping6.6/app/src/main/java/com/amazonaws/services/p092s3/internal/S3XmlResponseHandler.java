package com.amazonaws.services.p092s3.internal;

import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.http.HttpResponse;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.transform.Unmarshaller;
import java.io.InputStream;
import java.util.Map;

/* renamed from: com.amazonaws.services.s3.internal.S3XmlResponseHandler */
/* loaded from: classes2.dex */
public class S3XmlResponseHandler<T> extends AbstractS3ResponseHandler<T> {

    /* renamed from: b */
    private static final Log f8435b = LogFactory.m65836a("com.amazonaws.request");

    /* renamed from: a */
    private Unmarshaller<T, InputStream> f8436a;

    /* renamed from: c */
    private Map<String, String> f8437c;

    public S3XmlResponseHandler(Unmarshaller<T, InputStream> unmarshaller) {
        this.f8436a = unmarshaller;
    }

    /* renamed from: c */
    public AmazonWebServiceResponse<T> mo62299b(HttpResponse httpResponse) throws Exception {
        AmazonWebServiceResponse<T> a = m63335a(httpResponse);
        this.f8437c = httpResponse.m65963a();
        if (this.f8436a != null) {
            f8435b.mo65853a("Beginning to parse service response XML");
            T a2 = this.f8436a.mo62018a(httpResponse.m65962b());
            f8435b.mo65853a("Done parsing service response XML");
            a.m66402a((AmazonWebServiceResponse<T>) a2);
        }
        return a;
    }

    /* renamed from: b */
    public Map<String, String> m63258b() {
        return this.f8437c;
    }
}
