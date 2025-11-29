package org.apache.http.client.protocol;

import java.io.IOException;
import java.util.List;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public class RequestAcceptEncoding implements HttpRequestInterceptor {

    /* renamed from: a */
    public final String f42733a;

    public RequestAcceptEncoding(List<String> list) {
        if (list == null || list.isEmpty()) {
            this.f42733a = "gzip,deflate";
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append(list.get(i));
        }
        this.f42733a = sb.toString();
    }

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest httpRequest, HttpContext httpContext) throws HttpException, IOException {
        RequestConfig p = HttpClientContext.m1981a(httpContext).m1968p();
        if (!httpRequest.mo729d("Accept-Encoding") && p.m2046n()) {
            httpRequest.mo739a("Accept-Encoding", this.f42733a);
        }
    }

    public RequestAcceptEncoding() {
        this(null);
    }
}
