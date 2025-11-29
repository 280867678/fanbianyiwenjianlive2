package org.apache.http.conn.routing;

import java.net.InetAddress;
import org.apache.http.HttpHost;
import org.apache.http.conn.routing.RouteInfo;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;
import org.apache.http.util.LangUtils;

/* loaded from: classes3.dex */
public final class RouteTracker implements RouteInfo, Cloneable {

    /* renamed from: a */
    public final HttpHost f42852a;

    /* renamed from: b */
    public final InetAddress f42853b;

    /* renamed from: c */
    public boolean f42854c;

    /* renamed from: d */
    public HttpHost[] f42855d;

    /* renamed from: e */
    public RouteInfo.TunnelType f42856e;

    /* renamed from: f */
    public RouteInfo.LayerType f42857f;

    /* renamed from: g */
    public boolean f42858g;

    public RouteTracker(HttpHost httpHost, InetAddress inetAddress) {
        Args.m475a(httpHost, "Target host");
        this.f42852a = httpHost;
        this.f42853b = inetAddress;
        this.f42856e = RouteInfo.TunnelType.PLAIN;
        this.f42857f = RouteInfo.LayerType.PLAIN;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    /* renamed from: A */
    public final boolean mo1840A() {
        return this.f42858g;
    }

    /* renamed from: a */
    public final void m1836a(boolean z) {
        Asserts.m467a(!this.f42854c, "Already connected");
        this.f42854c = true;
        this.f42858g = z;
    }

    /* renamed from: b */
    public final void m1835b(HttpHost httpHost, boolean z) {
        Args.m475a(httpHost, "Proxy host");
        Asserts.m467a(this.f42854c, "No tunnel unless connected");
        Asserts.m468a(this.f42855d, "No tunnel without proxy");
        HttpHost[] httpHostArr = this.f42855d;
        HttpHost[] httpHostArr2 = new HttpHost[httpHostArr.length + 1];
        System.arraycopy(httpHostArr, 0, httpHostArr2, 0, httpHostArr.length);
        httpHostArr2[httpHostArr2.length - 1] = httpHost;
        this.f42855d = httpHostArr2;
        this.f42858g = z;
    }

    /* renamed from: c */
    public final void m1832c(boolean z) {
        Asserts.m467a(this.f42854c, "No tunnel unless connected");
        Asserts.m468a(this.f42855d, "No tunnel without proxy");
        this.f42856e = RouteInfo.TunnelType.TUNNELLED;
        this.f42858g = z;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    /* renamed from: d */
    public final HttpHost mo1831d() {
        HttpHost[] httpHostArr = this.f42855d;
        if (httpHostArr == null) {
            return null;
        }
        return httpHostArr[0];
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    /* renamed from: e */
    public final HttpHost mo1830e() {
        return this.f42852a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RouteTracker)) {
            return false;
        }
        RouteTracker routeTracker = (RouteTracker) obj;
        return this.f42854c == routeTracker.f42854c && this.f42858g == routeTracker.f42858g && this.f42856e == routeTracker.f42856e && this.f42857f == routeTracker.f42857f && LangUtils.m430a(this.f42852a, routeTracker.f42852a) && LangUtils.m430a(this.f42853b, routeTracker.f42853b) && LangUtils.m429a((Object[]) this.f42855d, (Object[]) routeTracker.f42855d);
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    /* renamed from: f */
    public final boolean mo1829f() {
        return this.f42857f == RouteInfo.LayerType.LAYERED;
    }

    /* renamed from: g */
    public final boolean m1828g() {
        return this.f42854c;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    public final InetAddress getLocalAddress() {
        return this.f42853b;
    }

    /* renamed from: h */
    public void m1827h() {
        this.f42854c = false;
        this.f42855d = null;
        this.f42856e = RouteInfo.TunnelType.PLAIN;
        this.f42857f = RouteInfo.LayerType.PLAIN;
        this.f42858g = false;
    }

    public final int hashCode() {
        int a = LangUtils.m432a(LangUtils.m432a(17, this.f42852a), this.f42853b);
        HttpHost[] httpHostArr = this.f42855d;
        if (httpHostArr != null) {
            for (HttpHost httpHost : httpHostArr) {
                a = LangUtils.m432a(a, httpHost);
            }
        }
        return LangUtils.m432a(LangUtils.m432a(LangUtils.m431a(LangUtils.m431a(a, this.f42854c), this.f42858g), this.f42856e), this.f42857f);
    }

    /* renamed from: i */
    public final HttpRoute m1826i() {
        if (!this.f42854c) {
            return null;
        }
        return new HttpRoute(this.f42852a, this.f42853b, this.f42855d, this.f42858g, this.f42856e, this.f42857f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((mo1839a() * 30) + 50);
        sb.append("RouteTracker[");
        InetAddress inetAddress = this.f42853b;
        if (inetAddress != null) {
            sb.append(inetAddress);
            sb.append("->");
        }
        sb.append('{');
        if (this.f42854c) {
            sb.append('c');
        }
        if (this.f42856e == RouteInfo.TunnelType.TUNNELLED) {
            sb.append('t');
        }
        if (this.f42857f == RouteInfo.LayerType.LAYERED) {
            sb.append('l');
        }
        if (this.f42858g) {
            sb.append('s');
        }
        sb.append("}->");
        HttpHost[] httpHostArr = this.f42855d;
        if (httpHostArr != null) {
            for (HttpHost httpHost : httpHostArr) {
                sb.append(httpHost);
                sb.append("->");
            }
        }
        sb.append(this.f42852a);
        sb.append(']');
        return sb.toString();
    }

    /* renamed from: a */
    public final void m1837a(HttpHost httpHost, boolean z) {
        Args.m475a(httpHost, "Proxy host");
        Asserts.m467a(!this.f42854c, "Already connected");
        this.f42854c = true;
        this.f42855d = new HttpHost[]{httpHost};
        this.f42858g = z;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    /* renamed from: c */
    public final boolean mo1833c() {
        return this.f42856e == RouteInfo.TunnelType.TUNNELLED;
    }

    public RouteTracker(HttpRoute httpRoute) {
        this(httpRoute.mo1830e(), httpRoute.getLocalAddress());
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    /* renamed from: a */
    public final int mo1839a() {
        if (!this.f42854c) {
            return 0;
        }
        HttpHost[] httpHostArr = this.f42855d;
        if (httpHostArr == null) {
            return 1;
        }
        return 1 + httpHostArr.length;
    }

    /* renamed from: b */
    public final void m1834b(boolean z) {
        Asserts.m467a(this.f42854c, "No layered protocol unless connected");
        this.f42857f = RouteInfo.LayerType.LAYERED;
        this.f42858g = z;
    }

    @Override // org.apache.http.conn.routing.RouteInfo
    /* renamed from: a */
    public final HttpHost mo1838a(int i) {
        Args.m478a(i, "Hop index");
        int a = mo1839a();
        Args.m473a(i < a, "Hop index exceeds tracked route length");
        if (i < a - 1) {
            return this.f42855d[i];
        }
        return this.f42852a;
    }
}
