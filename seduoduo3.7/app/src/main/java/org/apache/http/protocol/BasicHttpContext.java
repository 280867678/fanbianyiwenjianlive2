package org.apache.http.protocol;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class BasicHttpContext implements HttpContext {

    /* renamed from: a */
    public final HttpContext f44166a;

    /* renamed from: b */
    public final Map<String, Object> f44167b;

    public BasicHttpContext() {
        this(null);
    }

    @Override // org.apache.http.protocol.HttpContext
    /* renamed from: a */
    public void mo488a(String str, Object obj) {
        Args.m475a(str, "Id");
        if (obj != null) {
            this.f44167b.put(str, obj);
        } else {
            this.f44167b.remove(str);
        }
    }

    @Override // org.apache.http.protocol.HttpContext
    public Object getAttribute(String str) {
        HttpContext httpContext;
        Args.m475a(str, "Id");
        Object obj = this.f44167b.get(str);
        return (obj != null || (httpContext = this.f44166a) == null) ? obj : httpContext.getAttribute(str);
    }

    public String toString() {
        return this.f44167b.toString();
    }

    public BasicHttpContext(HttpContext httpContext) {
        this.f44167b = new ConcurrentHashMap();
        this.f44166a = httpContext;
    }

    /* renamed from: a */
    public void mo489a() {
        this.f44167b.clear();
    }
}
