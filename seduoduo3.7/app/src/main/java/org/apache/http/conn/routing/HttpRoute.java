package org.apache.http.conn.routing;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.apache.http.HttpHost;
import org.apache.http.conn.routing.RouteInfo;
import org.apache.http.util.Args;
import org.apache.http.util.LangUtils;

/* loaded from: classes3.dex */
public final class HttpRoute implements RouteInfo, Cloneable {

    /* renamed from: a */
    public final HttpHost f42840a;

    /* renamed from: b */
    public final InetAddress f42841b;

    /* renamed from: c */
    public final List<HttpHost> f42842c;

    /* renamed from: d */
    public final RouteInfo.TunnelType f42843d;

    /* renamed from: e */
    public final RouteInfo.LayerType f42844e;

    /* renamed from: f */
    public final boolean f42845f;

    public HttpRoute(HttpHost httpHost, InetAddress inetAddress, List<HttpHost> list, boolean z, RouteInfo.TunnelType tunnelType, RouteInfo.LayerType layerType) {
        Args.m475a(httpHost, "Target host");
        this.f42840a = m1843a(httpHost);
        this.f42841b = inetAddress;
        if (list == null || list.isEmpty()) {
            this.f42842c = null;
        } else {
            this.f42842c = new ArrayList(list);
        }
        if (tunnelType == RouteInfo.TunnelType.TUNNELLED) {
            Args.m473a(this.f42842c != null, "Proxy required if tunnelled");
        }
        this.f42845f = z;
        this.f42843d = tunnelType == null ? RouteInfo.TunnelType.PLAIN : tunnelType;
        this.f42844e = layerType == null ? RouteInfo.LayerType.PLAIN : layerType;
    }

    /* renamed from: a */
    public static int m1844a(String str) {
        if ("http".equalsIgnoreCase(str)) {
            return 80;
        }
        return "https".equalsIgnoreCase(str) ? 443 : -1;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    /* renamed from: A */
    public final boolean mo1840A() {
        return this.f42845f;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    /* renamed from: c */
    public final boolean mo1833c() {
        return this.f42843d == RouteInfo.TunnelType.TUNNELLED;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    /* renamed from: d */
    public final HttpHost mo1831d() {
        List<HttpHost> list = this.f42842c;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.f42842c.get(0);
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    /* renamed from: e */
    public final HttpHost mo1830e() {
        return this.f42840a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HttpRoute)) {
            return false;
        }
        HttpRoute httpRoute = (HttpRoute) obj;
        return this.f42845f == httpRoute.f42845f && this.f42843d == httpRoute.f42843d && this.f42844e == httpRoute.f42844e && LangUtils.m430a(this.f42840a, httpRoute.f42840a) && LangUtils.m430a(this.f42841b, httpRoute.f42841b) && LangUtils.m430a(this.f42842c, httpRoute.f42842c);
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    /* renamed from: f */
    public final boolean mo1829f() {
        return this.f42844e == RouteInfo.LayerType.LAYERED;
    }

    /* renamed from: g */
    public final InetSocketAddress m1842g() {
        InetAddress inetAddress = this.f42841b;
        if (inetAddress != null) {
            return new InetSocketAddress(inetAddress, 0);
        }
        return null;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public final InetAddress getLocalAddress() {
        return this.f42841b;
    }

    public final int hashCode() {
        int a = LangUtils.m432a(LangUtils.m432a(17, this.f42840a), this.f42841b);
        List<HttpHost> list = this.f42842c;
        if (list != null) {
            for (HttpHost httpHost : list) {
                a = LangUtils.m432a(a, httpHost);
            }
        }
        return LangUtils.m432a(LangUtils.m432a(LangUtils.m431a(a, this.f42845f), this.f42843d), this.f42844e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((mo1839a() * 30) + 50);
        InetAddress inetAddress = this.f42841b;
        if (inetAddress != null) {
            sb.append(inetAddress);
            sb.append("->");
        }
        sb.append('{');
        if (this.f42843d == RouteInfo.TunnelType.TUNNELLED) {
            sb.append('t');
        }
        if (this.f42844e == RouteInfo.LayerType.LAYERED) {
            sb.append('l');
        }
        if (this.f42845f) {
            sb.append('s');
        }
        sb.append("}->");
        List<HttpHost> list = this.f42842c;
        if (list != null) {
            for (HttpHost httpHost : list) {
                sb.append(httpHost);
                sb.append("->");
            }
        }
        sb.append(this.f42840a);
        return sb.toString();
    }

    /* renamed from: a */
    public static HttpHost m1843a(HttpHost httpHost) {
        if (httpHost.m2112e() >= 0) {
            return httpHost;
        }
        InetAddress c = httpHost.m2114c();
        String f = httpHost.m2111f();
        return c != null ? new HttpHost(c, m1844a(f), f) : new HttpHost(httpHost.m2113d(), m1844a(f), f);
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    /* renamed from: a */
    public final int mo1839a() {
        List<HttpHost> list = this.f42842c;
        if (list != null) {
            return 1 + list.size();
        }
        return 1;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    /* renamed from: a */
    public final HttpHost mo1838a(int i) {
        Args.m478a(i, "Hop index");
        int a = mo1839a();
        Args.m473a(i < a, "Hop index exceeds tracked route length");
        return i < a - 1 ? this.f42842c.get(i) : this.f42840a;
    }

    public HttpRoute(HttpHost httpHost, InetAddress inetAddress, HttpHost[] httpHostArr, boolean z, RouteInfo.TunnelType tunnelType, RouteInfo.LayerType layerType) {
        this(httpHost, inetAddress, httpHostArr != null ? Arrays.asList(httpHostArr) : null, z, tunnelType, layerType);
    }

    public HttpRoute(HttpHost httpHost, InetAddress inetAddress, boolean z) {
        this(httpHost, inetAddress, Collections.emptyList(), z, RouteInfo.TunnelType.PLAIN, RouteInfo.LayerType.PLAIN);
    }

    public HttpRoute(HttpHost httpHost) {
        this(httpHost, (InetAddress) null, (List<HttpHost>) Collections.emptyList(), false, RouteInfo.TunnelType.PLAIN, RouteInfo.LayerType.PLAIN);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRoute(HttpHost httpHost, InetAddress inetAddress, HttpHost httpHost2, boolean z) {
        this(httpHost, inetAddress, Collections.singletonList(httpHost2), z, z ? RouteInfo.TunnelType.TUNNELLED : RouteInfo.TunnelType.PLAIN, z ? RouteInfo.LayerType.LAYERED : RouteInfo.LayerType.PLAIN);
        Args.m475a(httpHost2, "Proxy host");
    }
}
