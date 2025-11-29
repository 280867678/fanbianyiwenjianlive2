package org.apache.http.client.fluent;

import java.io.IOException;
import java.util.Locale;
import java.util.TimeZone;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.Configurable;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public class Request {

    /* renamed from: a */
    public static final Locale f42700a = Locale.US;

    /* renamed from: b */
    public static final TimeZone f42701b = TimeZone.getTimeZone("GMT");

    /* renamed from: c */
    public final InternalHttpRequest f42702c;

    /* renamed from: d */
    public Boolean f42703d;

    /* renamed from: e */
    public Integer f42704e;

    /* renamed from: f */
    public Integer f42705f;

    /* renamed from: g */
    public HttpHost f42706g;

    /* renamed from: a */
    public HttpResponse m2011a(HttpClient httpClient, HttpContext httpContext) throws ClientProtocolException, IOException {
        RequestConfig.Builder builder;
        if (httpClient instanceof Configurable) {
            builder = RequestConfig.m2058a(((Configurable) httpClient).mo1445S());
        } else {
            builder = RequestConfig.m2059a();
        }
        Boolean bool = this.f42703d;
        if (bool != null) {
            builder.m2025e(bool.booleanValue());
        }
        Integer num = this.f42704e;
        if (num != null) {
            builder.m2027d(num.intValue());
        }
        Integer num2 = this.f42705f;
        if (num2 != null) {
            builder.m2038a(num2.intValue());
        }
        HttpHost httpHost = this.f42706g;
        if (httpHost != null) {
            builder.m2034a(httpHost);
        }
        this.f42702c.m2012a(builder.m2039a());
        return httpClient.execute(this.f42702c, httpContext);
    }

    public String toString() {
        return this.f42702c.mo702h().toString();
    }
}
