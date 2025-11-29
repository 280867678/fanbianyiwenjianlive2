package org.apache.http.impl.conn;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.conn.params.ConnRouteParams;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.conn.routing.HttpRoutePlanner;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;

@Deprecated
/* loaded from: classes3.dex */
public class ProxySelectorRoutePlanner implements HttpRoutePlanner {

    /* renamed from: a */
    public final SchemeRegistry f43754a;

    /* renamed from: b */
    public ProxySelector f43755b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.apache.http.impl.conn.ProxySelectorRoutePlanner$1 */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class C53321 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f43756a = new int[Proxy.Type.values().length];

        static {
            try {
                f43756a[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43756a[Proxy.Type.HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43756a[Proxy.Type.SOCKS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public ProxySelectorRoutePlanner(SchemeRegistry schemeRegistry, ProxySelector proxySelector) {
        Args.m475a(schemeRegistry, "SchemeRegistry");
        this.f43754a = schemeRegistry;
        this.f43755b = proxySelector;
    }

    @Override // org.apache.http.conn.routing.HttpRoutePlanner
    /* renamed from: a */
    public HttpRoute mo979a(HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws HttpException {
        Args.m475a(httpRequest, "HTTP request");
        HttpRoute b = ConnRouteParams.m1849b(httpRequest.getParams());
        if (b != null) {
            return b;
        }
        Asserts.m468a(httpHost, "Target host");
        InetAddress c = ConnRouteParams.m1848c(httpRequest.getParams());
        HttpHost b2 = m978b(httpHost, httpRequest, httpContext);
        boolean d = this.f43754a.m1816b(httpHost.m2111f()).m1820d();
        if (b2 == null) {
            return new HttpRoute(httpHost, c, d);
        }
        return new HttpRoute(httpHost, c, b2, d);
    }

    /* renamed from: b */
    public HttpHost m978b(HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws HttpException {
        ProxySelector proxySelector = this.f43755b;
        if (proxySelector == null) {
            proxySelector = ProxySelector.getDefault();
        }
        if (proxySelector == null) {
            return null;
        }
        try {
            Proxy a = m980a(proxySelector.select(new URI(httpHost.m2109h())), httpHost, httpRequest, httpContext);
            if (a.type() != Proxy.Type.HTTP) {
                return null;
            }
            if (a.address() instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) a.address();
                return new HttpHost(m981a(inetSocketAddress), inetSocketAddress.getPort());
            }
            throw new HttpException("Unable to handle non-Inet proxy address: " + a.address());
        } catch (URISyntaxException e) {
            throw new HttpException("Cannot convert host to URI: " + httpHost, e);
        }
    }

    /* renamed from: a */
    public String m981a(InetSocketAddress inetSocketAddress) {
        return inetSocketAddress.isUnresolved() ? inetSocketAddress.getHostName() : inetSocketAddress.getAddress().getHostAddress();
    }

    /* renamed from: a */
    public Proxy m980a(List<Proxy> list, HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) {
        Args.m474a(list, "List of proxies");
        Proxy proxy = null;
        for (int i = 0; proxy == null && i < list.size(); i++) {
            Proxy proxy2 = list.get(i);
            int i2 = C53321.f43756a[proxy2.type().ordinal()];
            if (i2 == 1 || i2 == 2) {
                proxy = proxy2;
            }
        }
        return proxy == null ? Proxy.NO_PROXY : proxy;
    }
}
