package org.apache.http.impl.client;

import java.net.URI;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.ProtocolException;
import org.apache.http.client.RedirectHandler;
import org.apache.http.client.RedirectStrategy;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpHead;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.protocol.HttpContext;

@Deprecated
/* loaded from: classes3.dex */
public class DefaultRedirectStrategyAdaptor implements RedirectStrategy {

    /* renamed from: a */
    public final RedirectHandler f43255a;

    public DefaultRedirectStrategyAdaptor(RedirectHandler redirectHandler) {
        this.f43255a = redirectHandler;
    }

    @Override // org.apache.http.client.RedirectStrategy
    /* renamed from: a */
    public HttpUriRequest mo1490a(HttpRequest httpRequest, HttpResponse httpResponse, HttpContext httpContext) throws ProtocolException {
        URI locationURI = this.f43255a.getLocationURI(httpResponse, httpContext);
        if (httpRequest.mo702h().getMethod().equalsIgnoreCase("HEAD")) {
            return new HttpHead(locationURI);
        }
        return new HttpGet(locationURI);
    }

    @Override // org.apache.http.client.RedirectStrategy
    /* renamed from: b */
    public boolean mo1489b(HttpRequest httpRequest, HttpResponse httpResponse, HttpContext httpContext) throws ProtocolException {
        return this.f43255a.isRedirectRequested(httpResponse, httpContext);
    }

    /* renamed from: a */
    public RedirectHandler m1491a() {
        return this.f43255a;
    }
}
