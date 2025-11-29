package okhttp3;

import com.alipay.sdk.p113a.C1635b;
import com.alipay.sdk.util.C1705g;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.HttpUrl;
import okhttp3.internal.C7516c;

/* renamed from: okhttp3.a */
/* loaded from: classes2.dex */
public final class Address {

    /* renamed from: a */
    final HttpUrl f36369a;

    /* renamed from: b */
    final Dns f36370b;

    /* renamed from: c */
    final SocketFactory f36371c;

    /* renamed from: d */
    final Authenticator f36372d;

    /* renamed from: e */
    final List<Protocol> f36373e;

    /* renamed from: f */
    final List<ConnectionSpec> f36374f;

    /* renamed from: g */
    final ProxySelector f36375g;
    @Nullable

    /* renamed from: h */
    final Proxy f36376h;
    @Nullable

    /* renamed from: i */
    final SSLSocketFactory f36377i;
    @Nullable

    /* renamed from: j */
    final HostnameVerifier f36378j;
    @Nullable

    /* renamed from: k */
    final CertificatePinner f36379k;

    public Address(String str, int i, Dns qVar, SocketFactory socketFactory, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable HostnameVerifier hostnameVerifier, @Nullable CertificatePinner gVar, Authenticator bVar, @Nullable Proxy proxy, List<Protocol> list, List<ConnectionSpec> list2, ProxySelector proxySelector) {
        this.f36369a = new HttpUrl.C7582a().m989a(sSLSocketFactory != null ? C1635b.f11118a : "http").m967f(str).m991a(i).m977c();
        if (qVar != null) {
            this.f36370b = qVar;
            if (socketFactory != null) {
                this.f36371c = socketFactory;
                if (bVar != null) {
                    this.f36372d = bVar;
                    if (list != null) {
                        this.f36373e = C7516c.m1624a(list);
                        if (list2 != null) {
                            this.f36374f = C7516c.m1624a(list2);
                            if (proxySelector != null) {
                                this.f36375g = proxySelector;
                                this.f36376h = proxy;
                                this.f36377i = sSLSocketFactory;
                                this.f36378j = hostnameVerifier;
                                this.f36379k = gVar;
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

    /* renamed from: a */
    public HttpUrl m1917a() {
        return this.f36369a;
    }

    /* renamed from: b */
    public Dns m1915b() {
        return this.f36370b;
    }

    /* renamed from: c */
    public SocketFactory m1914c() {
        return this.f36371c;
    }

    /* renamed from: d */
    public Authenticator m1913d() {
        return this.f36372d;
    }

    /* renamed from: e */
    public List<Protocol> m1912e() {
        return this.f36373e;
    }

    /* renamed from: f */
    public List<ConnectionSpec> m1911f() {
        return this.f36374f;
    }

    /* renamed from: g */
    public ProxySelector m1910g() {
        return this.f36375g;
    }

    @Nullable
    /* renamed from: h */
    public Proxy m1909h() {
        return this.f36376h;
    }

    @Nullable
    /* renamed from: i */
    public SSLSocketFactory m1908i() {
        return this.f36377i;
    }

    @Nullable
    /* renamed from: j */
    public HostnameVerifier m1907j() {
        return this.f36378j;
    }

    @Nullable
    /* renamed from: k */
    public CertificatePinner m1906k() {
        return this.f36379k;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof Address) {
            Address aVar = (Address) obj;
            if (this.f36369a.equals(aVar.f36369a) && m1916a(aVar)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((((((((((527 + this.f36369a.hashCode()) * 31) + this.f36370b.hashCode()) * 31) + this.f36372d.hashCode()) * 31) + this.f36373e.hashCode()) * 31) + this.f36374f.hashCode()) * 31) + this.f36375g.hashCode()) * 31;
        Proxy proxy = this.f36376h;
        int i = 0;
        int hashCode2 = (hashCode + (proxy != null ? proxy.hashCode() : 0)) * 31;
        SSLSocketFactory sSLSocketFactory = this.f36377i;
        int hashCode3 = (hashCode2 + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
        HostnameVerifier hostnameVerifier = this.f36378j;
        int hashCode4 = (hashCode3 + (hostnameVerifier != null ? hostnameVerifier.hashCode() : 0)) * 31;
        CertificatePinner gVar = this.f36379k;
        if (gVar != null) {
            i = gVar.hashCode();
        }
        return hashCode4 + i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m1916a(Address aVar) {
        return this.f36370b.equals(aVar.f36370b) && this.f36372d.equals(aVar.f36372d) && this.f36373e.equals(aVar.f36373e) && this.f36374f.equals(aVar.f36374f) && this.f36375g.equals(aVar.f36375g) && C7516c.m1639a(this.f36376h, aVar.f36376h) && C7516c.m1639a(this.f36377i, aVar.f36377i) && C7516c.m1639a(this.f36378j, aVar.f36378j) && C7516c.m1639a(this.f36379k, aVar.f36379k) && m1917a().m1006j() == aVar.m1917a().m1006j();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Address{");
        sb.append(this.f36369a.m1007i());
        sb.append(":");
        sb.append(this.f36369a.m1006j());
        if (this.f36376h != null) {
            sb.append(", proxy=");
            sb.append(this.f36376h);
        } else {
            sb.append(", proxySelector=");
            sb.append(this.f36375g);
        }
        sb.append(C1705g.f11538d);
        return sb.toString();
    }
}
