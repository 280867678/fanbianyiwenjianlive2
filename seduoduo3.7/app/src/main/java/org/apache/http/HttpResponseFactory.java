package org.apache.http;

import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public interface HttpResponseFactory {
    /* renamed from: a */
    HttpResponse mo1669a(ProtocolVersion protocolVersion, int i, HttpContext httpContext);

    /* renamed from: a */
    HttpResponse mo1668a(StatusLine statusLine, HttpContext httpContext);
}
