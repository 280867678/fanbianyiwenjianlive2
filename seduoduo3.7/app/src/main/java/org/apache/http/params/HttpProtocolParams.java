package org.apache.http.params;

import org.apache.http.HttpVersion;
import org.apache.http.ProtocolVersion;
import org.apache.http.protocol.HTTP;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public final class HttpProtocolParams implements CoreProtocolPNames {
    /* renamed from: a */
    public static String m610a(HttpParams httpParams) {
        Args.m475a(httpParams, "HTTP parameters");
        String str = (String) httpParams.getParameter("http.protocol.element-charset");
        return str == null ? HTTP.f44175b.name() : str;
    }

    /* renamed from: b */
    public static ProtocolVersion m606b(HttpParams httpParams) {
        Args.m475a(httpParams, "HTTP parameters");
        Object parameter = httpParams.getParameter("http.protocol.version");
        if (parameter == null) {
            return HttpVersion.f42566f;
        }
        return (ProtocolVersion) parameter;
    }

    /* renamed from: a */
    public static void m609a(HttpParams httpParams, String str) {
        Args.m475a(httpParams, "HTTP parameters");
        httpParams.setParameter("http.protocol.content-charset", str);
    }

    /* renamed from: b */
    public static void m605b(HttpParams httpParams, String str) {
        Args.m475a(httpParams, "HTTP parameters");
        httpParams.setParameter("http.useragent", str);
    }

    /* renamed from: a */
    public static void m608a(HttpParams httpParams, ProtocolVersion protocolVersion) {
        Args.m475a(httpParams, "HTTP parameters");
        httpParams.setParameter("http.protocol.version", protocolVersion);
    }

    /* renamed from: a */
    public static void m607a(HttpParams httpParams, boolean z) {
        Args.m475a(httpParams, "HTTP parameters");
        httpParams.mo616a("http.protocol.expect-continue", z);
    }
}
