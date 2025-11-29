package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.HttpHeader;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class HttpHeaderJsonMarshaller {

    /* renamed from: a */
    private static HttpHeaderJsonMarshaller f8019a;

    HttpHeaderJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64052a(HttpHeader httpHeader, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (httpHeader.getHeaderName() != null) {
            String headerName = httpHeader.getHeaderName();
            awsJsonWriter.mo61786a("headerName");
            awsJsonWriter.mo61781b(headerName);
        }
        if (httpHeader.getHeaderValue() != null) {
            String headerValue = httpHeader.getHeaderValue();
            awsJsonWriter.mo61786a("headerValue");
            awsJsonWriter.mo61781b(headerValue);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static HttpHeaderJsonMarshaller m64053a() {
        if (f8019a == null) {
            f8019a = new HttpHeaderJsonMarshaller();
        }
        return f8019a;
    }
}
