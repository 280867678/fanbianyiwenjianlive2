package org.apache.http.impl.conn;

import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.conn.SchemePortResolver;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class DefaultProxyRoutePlanner extends DefaultRoutePlanner {

    /* renamed from: b */
    public final HttpHost f43689b;

    public DefaultProxyRoutePlanner(HttpHost httpHost, SchemePortResolver schemePortResolver) {
        super(schemePortResolver);
        Args.m475a(httpHost, "Proxy host");
        this.f43689b = httpHost;
    }

    @Override // org.apache.http.impl.conn.DefaultRoutePlanner
    /* renamed from: b */
    public HttpHost mo966b(HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws HttpException {
        return this.f43689b;
    }
}
