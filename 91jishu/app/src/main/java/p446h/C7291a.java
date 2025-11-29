package p446h;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import p421f.p435x.p437c.C7261l;
import p446h.C7553w;
import p446h.p447i0.C7340b;

/* renamed from: h.a */
/* loaded from: classes2.dex */
public final class C7291a {

    /* renamed from: a */
    private final C7553w f29227a;

    /* renamed from: b */
    private final List<EnumC7298b0> f29228b;

    /* renamed from: c */
    private final List<C7524l> f29229c;

    /* renamed from: d */
    private final AbstractC7535r f29230d;

    /* renamed from: e */
    private final SocketFactory f29231e;

    /* renamed from: f */
    private final SSLSocketFactory f29232f;

    /* renamed from: g */
    private final HostnameVerifier f29233g;

    /* renamed from: h */
    private final C7327g f29234h;

    /* renamed from: i */
    private final AbstractC7295b f29235i;

    /* renamed from: j */
    private final Proxy f29236j;

    /* renamed from: k */
    private final ProxySelector f29237k;

    public C7291a(String str, int i, AbstractC7535r abstractC7535r, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C7327g c7327g, AbstractC7295b abstractC7295b, Proxy proxy, List<? extends EnumC7298b0> list, List<C7524l> list2, ProxySelector proxySelector) {
        C7261l.m1863e(str, "uriHost");
        C7261l.m1863e(abstractC7535r, "dns");
        C7261l.m1863e(socketFactory, "socketFactory");
        C7261l.m1863e(abstractC7295b, "proxyAuthenticator");
        C7261l.m1863e(list, "protocols");
        C7261l.m1863e(list2, "connectionSpecs");
        C7261l.m1863e(proxySelector, "proxySelector");
        this.f29230d = abstractC7535r;
        this.f29231e = socketFactory;
        this.f29232f = sSLSocketFactory;
        this.f29233g = hostnameVerifier;
        this.f29234h = c7327g;
        this.f29235i = abstractC7295b;
        this.f29236j = proxy;
        this.f29237k = proxySelector;
        this.f29227a = new C7553w.C7554a().m742q(sSLSocketFactory != null ? "https" : "http").m752g(str).m746m(i).m756c();
        this.f29228b = C7340b.m1523O(list);
        this.f29229c = C7340b.m1523O(list2);
    }

    /* renamed from: a */
    public final C7327g m1792a() {
        return this.f29234h;
    }

    /* renamed from: b */
    public final List<C7524l> m1791b() {
        return this.f29229c;
    }

    /* renamed from: c */
    public final AbstractC7535r m1790c() {
        return this.f29230d;
    }

    /* renamed from: d */
    public final boolean m1789d(C7291a c7291a) {
        C7261l.m1863e(c7291a, "that");
        return C7261l.m1867a(this.f29230d, c7291a.f29230d) && C7261l.m1867a(this.f29235i, c7291a.f29235i) && C7261l.m1867a(this.f29228b, c7291a.f29228b) && C7261l.m1867a(this.f29229c, c7291a.f29229c) && C7261l.m1867a(this.f29237k, c7291a.f29237k) && C7261l.m1867a(this.f29236j, c7291a.f29236j) && C7261l.m1867a(this.f29232f, c7291a.f29232f) && C7261l.m1867a(this.f29233g, c7291a.f29233g) && C7261l.m1867a(this.f29234h, c7291a.f29234h) && this.f29227a.m765n() == c7291a.f29227a.m765n();
    }

    /* renamed from: e */
    public final HostnameVerifier m1788e() {
        return this.f29233g;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7291a) {
            C7291a c7291a = (C7291a) obj;
            if (C7261l.m1867a(this.f29227a, c7291a.f29227a) && m1789d(c7291a)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final List<EnumC7298b0> m1787f() {
        return this.f29228b;
    }

    /* renamed from: g */
    public final Proxy m1786g() {
        return this.f29236j;
    }

    /* renamed from: h */
    public final AbstractC7295b m1785h() {
        return this.f29235i;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.f29227a.hashCode()) * 31) + this.f29230d.hashCode()) * 31) + this.f29235i.hashCode()) * 31) + this.f29228b.hashCode()) * 31) + this.f29229c.hashCode()) * 31) + this.f29237k.hashCode()) * 31) + Objects.hashCode(this.f29236j)) * 31) + Objects.hashCode(this.f29232f)) * 31) + Objects.hashCode(this.f29233g)) * 31) + Objects.hashCode(this.f29234h);
    }

    /* renamed from: i */
    public final ProxySelector m1784i() {
        return this.f29237k;
    }

    /* renamed from: j */
    public final SocketFactory m1783j() {
        return this.f29231e;
    }

    /* renamed from: k */
    public final SSLSocketFactory m1782k() {
        return this.f29232f;
    }

    /* renamed from: l */
    public final C7553w m1781l() {
        return this.f29227a;
    }

    public String toString() {
        StringBuilder sb;
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Address{");
        sb2.append(this.f29227a.m770i());
        sb2.append(':');
        sb2.append(this.f29227a.m765n());
        sb2.append(", ");
        if (this.f29236j != null) {
            sb = new StringBuilder();
            sb.append("proxy=");
            obj = this.f29236j;
        } else {
            sb = new StringBuilder();
            sb.append("proxySelector=");
            obj = this.f29237k;
        }
        sb.append(obj);
        sb2.append(sb.toString());
        sb2.append("}");
        return sb2.toString();
    }
}
