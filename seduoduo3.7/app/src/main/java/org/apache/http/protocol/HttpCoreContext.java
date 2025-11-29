package org.apache.http.protocol;

import org.apache.http.HttpConnection;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class HttpCoreContext implements HttpContext {

    /* renamed from: a */
    public final HttpContext f44176a;

    public HttpCoreContext(HttpContext httpContext) {
        this.f44176a = httpContext;
    }

    /* renamed from: a */
    public static HttpCoreContext m520a(HttpContext httpContext) {
        Args.m475a(httpContext, "HTTP context");
        return httpContext instanceof HttpCoreContext ? (HttpCoreContext) httpContext : new HttpCoreContext(httpContext);
    }

    /* renamed from: b */
    public HttpRequest m519b() {
        return (HttpRequest) m521a("http.request", (Class<Object>) HttpRequest.class);
    }

    /* renamed from: c */
    public HttpHost m518c() {
        return (HttpHost) m521a("http.target_host", (Class<Object>) HttpHost.class);
    }

    /* renamed from: d */
    public boolean m517d() {
        Boolean bool = (Boolean) m521a("http.request_sent", (Class<Object>) Boolean.class);
        return bool != null && bool.booleanValue();
    }

    @Override // org.apache.http.protocol.HttpContext
    public Object getAttribute(String str) {
        return this.f44176a.getAttribute(str);
    }

    public HttpCoreContext() {
        this.f44176a = new BasicHttpContext();
    }

    @Override // org.apache.http.protocol.HttpContext
    /* renamed from: a */
    public void mo488a(String str, Object obj) {
        this.f44176a.mo488a(str, obj);
    }

    /* renamed from: a */
    public <T> T m521a(String str, Class<T> cls) {
        Args.m475a(cls, "Attribute class");
        Object attribute = getAttribute(str);
        if (attribute == null) {
            return null;
        }
        return cls.cast(attribute);
    }

    /* renamed from: a */
    public HttpConnection m522a() {
        return (HttpConnection) m521a("http.connection", (Class<Object>) HttpConnection.class);
    }
}
