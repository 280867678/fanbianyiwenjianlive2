package g;

import e.a.a.d.c.b;
import g.k0.c;
import g.v;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: Address.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    final v f11717a;

    /* renamed from: b  reason: collision with root package name */
    final q f11718b;

    /* renamed from: c  reason: collision with root package name */
    final SocketFactory f11719c;

    /* renamed from: d  reason: collision with root package name */
    final b f11720d;

    /* renamed from: e  reason: collision with root package name */
    final List<a0> f11721e;

    /* renamed from: f  reason: collision with root package name */
    final List<l> f11722f;

    /* renamed from: g  reason: collision with root package name */
    final ProxySelector f11723g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    final Proxy f11724h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    final SSLSocketFactory f11725i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    final HostnameVerifier f11726j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    final g f11727k;

    public a(String str, int i2, q qVar, SocketFactory socketFactory, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable HostnameVerifier hostnameVerifier, @Nullable g gVar, b bVar, @Nullable Proxy proxy, List<a0> list, List<l> list2, ProxySelector proxySelector) {
        this.f11717a = new v.a().p(sSLSocketFactory != null ? b.SCHEME_HTTPS_TAG : b.SCHEME_HTTP_TAG).k(str).a(i2).a();
        if (qVar != null) {
            this.f11718b = qVar;
            if (socketFactory != null) {
                this.f11719c = socketFactory;
                if (bVar != null) {
                    this.f11720d = bVar;
                    if (list != null) {
                        this.f11721e = c.a(list);
                        if (list2 != null) {
                            this.f11722f = c.a(list2);
                            if (proxySelector != null) {
                                this.f11723g = proxySelector;
                                this.f11724h = proxy;
                                this.f11725i = sSLSocketFactory;
                                this.f11726j = hostnameVerifier;
                                this.f11727k = gVar;
                                return;
                            }
                            throw new NullPointerException("proxySelector == null");
                        }
                        throw new NullPointerException("connectionSpecs == null");
                    }
                    throw new NullPointerException("protocols == null");
                }
                throw new NullPointerException("proxyAuthenticator == null");
            }
            throw new NullPointerException("socketFactory == null");
        }
        throw new NullPointerException("dns == null");
    }

    @Nullable
    public g a() {
        return this.f11727k;
    }

    public List<l> b() {
        return this.f11722f;
    }

    public q c() {
        return this.f11718b;
    }

    @Nullable
    public HostnameVerifier d() {
        return this.f11726j;
    }

    public List<a0> e() {
        return this.f11721e;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f11717a.equals(aVar.f11717a) && a(aVar)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public Proxy f() {
        return this.f11724h;
    }

    public b g() {
        return this.f11720d;
    }

    public ProxySelector h() {
        return this.f11723g;
    }

    public int hashCode() {
        int hashCode = (((((((((((527 + this.f11717a.hashCode()) * 31) + this.f11718b.hashCode()) * 31) + this.f11720d.hashCode()) * 31) + this.f11721e.hashCode()) * 31) + this.f11722f.hashCode()) * 31) + this.f11723g.hashCode()) * 31;
        Proxy proxy = this.f11724h;
        int i2 = 0;
        int hashCode2 = (hashCode + (proxy != null ? proxy.hashCode() : 0)) * 31;
        SSLSocketFactory sSLSocketFactory = this.f11725i;
        int hashCode3 = (hashCode2 + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
        HostnameVerifier hostnameVerifier = this.f11726j;
        int hashCode4 = (hashCode3 + (hostnameVerifier != null ? hostnameVerifier.hashCode() : 0)) * 31;
        g gVar = this.f11727k;
        if (gVar != null) {
            i2 = gVar.hashCode();
        }
        return hashCode4 + i2;
    }

    public SocketFactory i() {
        return this.f11719c;
    }

    @Nullable
    public SSLSocketFactory j() {
        return this.f11725i;
    }

    public v k() {
        return this.f11717a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Address{");
        sb.append(this.f11717a.h());
        sb.append(":");
        sb.append(this.f11717a.n());
        if (this.f11724h != null) {
            sb.append(", proxy=");
            sb.append(this.f11724h);
        } else {
            sb.append(", proxySelector=");
            sb.append(this.f11723g);
        }
        sb.append("}");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(a aVar) {
        return this.f11718b.equals(aVar.f11718b) && this.f11720d.equals(aVar.f11720d) && this.f11721e.equals(aVar.f11721e) && this.f11722f.equals(aVar.f11722f) && this.f11723g.equals(aVar.f11723g) && c.a(this.f11724h, aVar.f11724h) && c.a(this.f11725i, aVar.f11725i) && c.a(this.f11726j, aVar.f11726j) && c.a(this.f11727k, aVar.f11727k) && k().n() == aVar.k().n();
    }
}
