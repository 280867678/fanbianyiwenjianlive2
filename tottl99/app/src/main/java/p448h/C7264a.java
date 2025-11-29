package p448h;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import p423f.p437x.p439c.C7234l;
import p448h.C7526w;
import p448h.p449i0.C7313b;

/* renamed from: h.a */
/* loaded from: classes2.dex */
public final class C7264a {

    /* renamed from: a */
    private final C7526w f26378a;

    /* renamed from: b */
    private final List<EnumC7271b0> f26379b;

    /* renamed from: c */
    private final List<C7497l> f26380c;

    /* renamed from: d */
    private final AbstractC7508r f26381d;

    /* renamed from: e */
    private final SocketFactory f26382e;

    /* renamed from: f */
    private final SSLSocketFactory f26383f;

    /* renamed from: g */
    private final HostnameVerifier f26384g;

    /* renamed from: h */
    private final C7300g f26385h;

    /* renamed from: i */
    private final AbstractC7268b f26386i;

    /* renamed from: j */
    private final Proxy f26387j;

    /* renamed from: k */
    private final ProxySelector f26388k;

    public C7264a(String str, int i, AbstractC7508r abstractC7508r, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C7300g c7300g, AbstractC7268b abstractC7268b, Proxy proxy, List<? extends EnumC7271b0> list, List<C7497l> list2, ProxySelector proxySelector) {
        C7234l.m30617e(str, "uriHost");
        C7234l.m30617e(abstractC7508r, "dns");
        C7234l.m30617e(socketFactory, "socketFactory");
        C7234l.m30617e(abstractC7268b, "proxyAuthenticator");
        C7234l.m30617e(list, "protocols");
        C7234l.m30617e(list2, "connectionSpecs");
        C7234l.m30617e(proxySelector, "proxySelector");
        this.f26381d = abstractC7508r;
        this.f26382e = socketFactory;
        this.f26383f = sSLSocketFactory;
        this.f26384g = hostnameVerifier;
        this.f26385h = c7300g;
        this.f26386i = abstractC7268b;
        this.f26387j = proxy;
        this.f26388k = proxySelector;
        this.f26378a = new C7526w.C7527a().mo25916q(sSLSocketFactory != null ? "https" : "http").mo25911g(str).mo25914m(i).mo25908c();
        this.f26379b = C7313b.m30991O(list);
        this.f26380c = C7313b.m30991O(list2);
    }

    /* renamed from: a */
    public final C7300g mo25062a() {
        return this.f26385h;
    }

    /* renamed from: b */
    public final List<C7497l> mo25063b() {
        return this.f26380c;
    }

    /* renamed from: c */
    public final AbstractC7508r mo25064c() {
        return this.f26381d;
    }

    /* renamed from: d */
    public final boolean mo25065d(C7264a c7264a) {
        C7234l.m30617e(c7264a, "that");
        return C7234l.m30613a(this.f26381d, c7264a.f26381d) && C7234l.m30613a(this.f26386i, c7264a.f26386i) && C7234l.m30613a(this.f26379b, c7264a.f26379b) && C7234l.m30613a(this.f26380c, c7264a.f26380c) && C7234l.m30613a(this.f26388k, c7264a.f26388k) && C7234l.m30613a(this.f26387j, c7264a.f26387j) && C7234l.m30613a(this.f26383f, c7264a.f26383f) && C7234l.m30613a(this.f26384g, c7264a.f26384g) && C7234l.m30613a(this.f26385h, c7264a.f26385h) && this.f26378a.mo25898n() == c7264a.f26378a.mo25898n();
    }

    /* renamed from: e */
    public final HostnameVerifier mo25066e() {
        return this.f26384g;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7264a) {
            C7264a c7264a = (C7264a) obj;
            if (C7234l.m30613a(this.f26378a, c7264a.f26378a) && mo25065d(c7264a)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final List<EnumC7271b0> mo25068f() {
        return this.f26379b;
    }

    /* renamed from: g */
    public final Proxy mo25069g() {
        return this.f26387j;
    }

    /* renamed from: h */
    public final AbstractC7268b mo25070h() {
        return this.f26386i;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.f26378a.hashCode()) * 31) + this.f26381d.hashCode()) * 31) + this.f26386i.hashCode()) * 31) + this.f26379b.hashCode()) * 31) + this.f26380c.hashCode()) * 31) + this.f26388k.hashCode()) * 31) + Objects.hashCode(this.f26387j)) * 31) + Objects.hashCode(this.f26383f)) * 31) + Objects.hashCode(this.f26384g)) * 31) + Objects.hashCode(this.f26385h);
    }

    /* renamed from: i */
    public final ProxySelector mo25072i() {
        return this.f26388k;
    }

    /* renamed from: j */
    public final SocketFactory mo25073j() {
        return this.f26382e;
    }

    /* renamed from: k */
    public final SSLSocketFactory mo25074k() {
        return this.f26383f;
    }

    /* renamed from: l */
    public final C7526w mo25075l() {
        return this.f26378a;
    }

    public String toString() {
        StringBuilder sb;
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Address{");
        sb2.append(this.f26378a.mo25893i());
        sb2.append(':');
        sb2.append(this.f26378a.mo25898n());
        sb2.append(", ");
        if (this.f26387j != null) {
            sb = new StringBuilder();
            sb.append("proxy=");
            obj = this.f26387j;
        } else {
            sb = new StringBuilder();
            sb.append("proxySelector=");
            obj = this.f26388k;
        }
        sb.append(obj);
        sb2.append(sb.toString());
        sb2.append("}");
        return sb2.toString();
    }
}
