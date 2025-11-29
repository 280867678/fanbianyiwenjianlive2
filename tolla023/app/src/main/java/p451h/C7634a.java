package p451h;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import p426f.p440x.p442c.C7603l;
import p451h.C7917w;
import p451h.p452k0.C7687b;

/* renamed from: h.a */
/* loaded from: classes2.dex */
public final class C7634a {

    /* renamed from: a */
    private final C7917w f29986a;

    /* renamed from: b */
    private final List<EnumC7641b0> f29987b;

    /* renamed from: c */
    private final List<C7888l> f29988c;

    /* renamed from: d */
    private final AbstractC7899r f29989d;

    /* renamed from: e */
    private final SocketFactory f29990e;

    /* renamed from: f */
    private final SSLSocketFactory f29991f;

    /* renamed from: g */
    private final HostnameVerifier f29992g;

    /* renamed from: h */
    private final C7670g f29993h;

    /* renamed from: i */
    private final AbstractC7638b f29994i;

    /* renamed from: j */
    private final Proxy f29995j;

    /* renamed from: k */
    private final ProxySelector f29996k;

    public C7634a(String str, int i, AbstractC7899r abstractC7899r, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C7670g c7670g, AbstractC7638b abstractC7638b, Proxy proxy, List<? extends EnumC7641b0> list, List<C7888l> list2, ProxySelector proxySelector) {
        C7603l.m1980e(str, "uriHost");
        C7603l.m1980e(abstractC7899r, "dns");
        C7603l.m1980e(socketFactory, "socketFactory");
        C7603l.m1980e(abstractC7638b, "proxyAuthenticator");
        C7603l.m1980e(list, "protocols");
        C7603l.m1980e(list2, "connectionSpecs");
        C7603l.m1980e(proxySelector, "proxySelector");
        this.f29989d = abstractC7899r;
        this.f29990e = socketFactory;
        this.f29991f = sSLSocketFactory;
        this.f29992g = hostnameVerifier;
        this.f29993h = c7670g;
        this.f29994i = abstractC7638b;
        this.f29995j = proxy;
        this.f29996k = proxySelector;
        this.f29986a = new C7917w.C7918a().m790q(sSLSocketFactory != null ? "https" : "http").m800g(str).m794m(i).m804c();
        this.f29987b = C7687b.m1625Q(list);
        this.f29988c = C7687b.m1625Q(list2);
    }

    /* renamed from: a */
    public final C7670g m1909a() {
        return this.f29993h;
    }

    /* renamed from: b */
    public final List<C7888l> m1908b() {
        return this.f29988c;
    }

    /* renamed from: c */
    public final AbstractC7899r m1907c() {
        return this.f29989d;
    }

    /* renamed from: d */
    public final boolean m1906d(C7634a c7634a) {
        C7603l.m1980e(c7634a, "that");
        return C7603l.m1984a(this.f29989d, c7634a.f29989d) && C7603l.m1984a(this.f29994i, c7634a.f29994i) && C7603l.m1984a(this.f29987b, c7634a.f29987b) && C7603l.m1984a(this.f29988c, c7634a.f29988c) && C7603l.m1984a(this.f29996k, c7634a.f29996k) && C7603l.m1984a(this.f29995j, c7634a.f29995j) && C7603l.m1984a(this.f29991f, c7634a.f29991f) && C7603l.m1984a(this.f29992g, c7634a.f29992g) && C7603l.m1984a(this.f29993h, c7634a.f29993h) && this.f29986a.m813n() == c7634a.f29986a.m813n();
    }

    /* renamed from: e */
    public final HostnameVerifier m1905e() {
        return this.f29992g;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7634a) {
            C7634a c7634a = (C7634a) obj;
            if (C7603l.m1984a(this.f29986a, c7634a.f29986a) && m1906d(c7634a)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final List<EnumC7641b0> m1904f() {
        return this.f29987b;
    }

    /* renamed from: g */
    public final Proxy m1903g() {
        return this.f29995j;
    }

    /* renamed from: h */
    public final AbstractC7638b m1902h() {
        return this.f29994i;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.f29986a.hashCode()) * 31) + this.f29989d.hashCode()) * 31) + this.f29994i.hashCode()) * 31) + this.f29987b.hashCode()) * 31) + this.f29988c.hashCode()) * 31) + this.f29996k.hashCode()) * 31) + Objects.hashCode(this.f29995j)) * 31) + Objects.hashCode(this.f29991f)) * 31) + Objects.hashCode(this.f29992g)) * 31) + Objects.hashCode(this.f29993h);
    }

    /* renamed from: i */
    public final ProxySelector m1901i() {
        return this.f29996k;
    }

    /* renamed from: j */
    public final SocketFactory m1900j() {
        return this.f29990e;
    }

    /* renamed from: k */
    public final SSLSocketFactory m1899k() {
        return this.f29991f;
    }

    /* renamed from: l */
    public final C7917w m1898l() {
        return this.f29986a;
    }

    public String toString() {
        StringBuilder sb;
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Address{");
        sb2.append(this.f29986a.m818i());
        sb2.append(':');
        sb2.append(this.f29986a.m813n());
        sb2.append(", ");
        if (this.f29995j != null) {
            sb = new StringBuilder();
            sb.append("proxy=");
            obj = this.f29995j;
        } else {
            sb = new StringBuilder();
            sb.append("proxySelector=");
            obj = this.f29996k;
        }
        sb.append(obj);
        sb2.append(sb.toString());
        sb2.append("}");
        return sb2.toString();
    }
}
