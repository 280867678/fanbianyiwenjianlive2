package org.apache.http.impl.client;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import javax.net.ssl.SSLException;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpRequest;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class DefaultHttpRequestRetryHandler implements HttpRequestRetryHandler {

    /* renamed from: a */
    public static final DefaultHttpRequestRetryHandler f43248a = new DefaultHttpRequestRetryHandler();

    /* renamed from: b */
    public final int f43249b;

    /* renamed from: c */
    public final boolean f43250c;

    /* renamed from: d */
    public final Set<Class<? extends IOException>> f43251d;

    public DefaultHttpRequestRetryHandler(int i, boolean z, Collection<Class<? extends IOException>> collection) {
        this.f43249b = i;
        this.f43250c = z;
        this.f43251d = new HashSet();
        for (Class<? extends IOException> cls : collection) {
            this.f43251d.add(cls);
        }
    }

    /* renamed from: a */
    public boolean mo1425a(HttpRequest httpRequest) {
        return !(httpRequest instanceof HttpEntityEnclosingRequest);
    }

    @Deprecated
    /* renamed from: b */
    public boolean m1495b(HttpRequest httpRequest) {
        if (httpRequest instanceof RequestWrapper) {
            httpRequest = ((RequestWrapper) httpRequest).m1431l();
        }
        return (httpRequest instanceof HttpUriRequest) && ((HttpUriRequest) httpRequest).mo1434g();
    }

    @Override // org.apache.http.client.HttpRequestRetryHandler
    public boolean retryRequest(IOException iOException, int i, HttpContext httpContext) {
        Args.m475a(iOException, "Exception parameter");
        Args.m475a(httpContext, "HTTP context");
        if (i > this.f43249b || this.f43251d.contains(iOException.getClass())) {
            return false;
        }
        for (Class<? extends IOException> cls : this.f43251d) {
            if (cls.isInstance(iOException)) {
                return false;
            }
        }
        HttpClientContext a = HttpClientContext.m1981a(httpContext);
        HttpRequest b = a.m519b();
        if (m1495b(b)) {
            return false;
        }
        return mo1425a(b) || !a.m517d() || this.f43250c;
    }

    public DefaultHttpRequestRetryHandler(int i, boolean z) {
        this(i, z, Arrays.asList(InterruptedIOException.class, UnknownHostException.class, ConnectException.class, SSLException.class));
    }

    public DefaultHttpRequestRetryHandler() {
        this(3, false);
    }
}
