package org.apache.http.conn.routing;

import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public interface HttpRoutePlanner {
    /* renamed from: a */
    HttpRoute mo979a(HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws HttpException;
}
