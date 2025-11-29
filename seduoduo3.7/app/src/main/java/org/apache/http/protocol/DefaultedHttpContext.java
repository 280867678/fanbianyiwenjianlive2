package org.apache.http.protocol;

import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public final class DefaultedHttpContext implements HttpContext {

    /* renamed from: a */
    public final HttpContext f44172a;

    /* renamed from: b */
    public final HttpContext f44173b;

    public DefaultedHttpContext(HttpContext httpContext, HttpContext httpContext2) {
        Args.m475a(httpContext, "HTTP context");
        this.f44172a = httpContext;
        this.f44173b = httpContext2;
    }

    @Override // org.apache.http.protocol.HttpContext
    /* renamed from: a */
    public void mo488a(String str, Object obj) {
        this.f44172a.mo488a(str, obj);
    }

    @Override // org.apache.http.protocol.HttpContext
    public Object getAttribute(String str) {
        Object attribute = this.f44172a.getAttribute(str);
        return attribute == null ? this.f44173b.getAttribute(str) : attribute;
    }

    public String toString() {
        return "[local: " + this.f44172a + "defaults: " + this.f44173b + "]";
    }
}
