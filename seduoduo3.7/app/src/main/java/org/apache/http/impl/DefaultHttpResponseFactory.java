package org.apache.http.impl;

import java.util.Locale;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseFactory;
import org.apache.http.ProtocolVersion;
import org.apache.http.ReasonPhraseCatalog;
import org.apache.http.StatusLine;
import org.apache.http.message.BasicHttpResponse;
import org.apache.http.message.BasicStatusLine;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class DefaultHttpResponseFactory implements HttpResponseFactory {

    /* renamed from: a */
    public static final DefaultHttpResponseFactory f43064a = new DefaultHttpResponseFactory();

    /* renamed from: b */
    public final ReasonPhraseCatalog f43065b;

    public DefaultHttpResponseFactory(ReasonPhraseCatalog reasonPhraseCatalog) {
        Args.m475a(reasonPhraseCatalog, "Reason phrase catalog");
        this.f43065b = reasonPhraseCatalog;
    }

    @Override // org.apache.http.HttpResponseFactory
    /* renamed from: a */
    public HttpResponse mo1669a(ProtocolVersion protocolVersion, int i, HttpContext httpContext) {
        Args.m475a(protocolVersion, "HTTP version");
        Locale a = m1667a(httpContext);
        return new BasicHttpResponse(new BasicStatusLine(protocolVersion, i, this.f43065b.mo1665a(i, a)), this.f43065b, a);
    }

    public DefaultHttpResponseFactory() {
        this(EnglishReasonPhraseCatalog.f43066a);
    }

    @Override // org.apache.http.HttpResponseFactory
    /* renamed from: a */
    public HttpResponse mo1668a(StatusLine statusLine, HttpContext httpContext) {
        Args.m475a(statusLine, "Status line");
        return new BasicHttpResponse(statusLine, this.f43065b, m1667a(httpContext));
    }

    /* renamed from: a */
    public Locale m1667a(HttpContext httpContext) {
        return Locale.getDefault();
    }
}
