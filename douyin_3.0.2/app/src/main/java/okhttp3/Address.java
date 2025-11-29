package okhttp3;

import com.alipay.sdk.p106a.C1423b;
import com.alipay.sdk.util.C1493g;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.HttpUrl;
import okhttp3.internal.C6448c;

/* renamed from: okhttp3.a */
/* loaded from: classes2.dex */
public final class Address {

    /* renamed from: a */
    final HttpUrl f32851a;

    /* renamed from: b */
    final Dns f32852b;

    /* renamed from: c */
    final SocketFactory f32853c;

    /* renamed from: d */
    final Authenticator f32854d;

    /* renamed from: e */
    final List<Protocol> f32855e;

    /* renamed from: f */
    final List<ConnectionSpec> f32856f;

    /* renamed from: g */
    final ProxySelector f32857g;
    @Nullable

    /* renamed from: h */
    final Proxy f32858h;
    @Nullable

    /* renamed from: i */
    final SSLSocketFactory f32859i;
    @Nullable

    /* renamed from: j */
    final HostnameVerifier f32860j;
    @Nullable

    /* renamed from: k */
    final CertificatePinner f32861k;

    public Address(String str, int i, Dns qVar, SocketFactory socketFactory, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable HostnameVerifier hostnameVerifier, @Nullable CertificatePinner gVar, Authenticator bVar, @Nullable Proxy proxy, List<Protocol> list, List<ConnectionSpec> list2, ProxySelector proxySelector) {
        this.f32851a = new HttpUrl.C6514a().m989a(sSLSocketFactory != null ? C1423b.f9588a : "http").m967f(str).m991a(i).m977c();
        if (qVar != null) {
            this.f32852b = qVar;
            if (socketFactory != null) {
                this.f32853c = socketFactory;
                if (bVar != null) {
                    this.f32854d = bVar;
                    if (list != null) {
                        this.f32855e = C6448c.m1624a(list);
                        if (list2 != null) {
                            this.f32856f = C6448c.m1624a(list2);
                            if (proxySelector != null) {
                                this.f32857g = proxySelector;
                                this.f32858h = proxy;
                                this.f32859i = sSLSocketFactory;
                                this.f32860j = hostnameVerifier;
                                this.f32861k = gVar;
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
        return this.f32851a;
    }

    /* renamed from: b */
    public Dns m1915b() {
        return this.f32852b;
    }

    /* renamed from: c */
    public SocketFactory m1914c() {
        return this.f32853c;
    }

    /* renamed from: d */
    public Authenticator m1913d() {
        return this.f32854d;
    }

    /* renamed from: e */
    public List<Protocol> m1912e() {
        return this.f32855e;
    }

    /* renamed from: f */
    public List<ConnectionSpec> m1911f() {
        return this.f32856f;
    }

    /* renamed from: g */
    public ProxySelector m1910g() {
        return this.f32857g;
    }

    @Nullable
    /* renamed from: h */
    public Proxy m1909h() {
        return this.f32858h;
    }

    @Nullable
    /* renamed from: i */
    public SSLSocketFactory m1908i() {
        return this.f32859i;
    }

    @Nullable
    /* renamed from: j */
    public HostnameVerifier m1907j() {
        return this.f32860j;
    }

    @Nullable
    /* renamed from: k */
    public CertificatePinner m1906k() {
        return this.f32861k;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof Address) {
            Address aVar = (Address) obj;
            if (this.f32851a.equals(aVar.f32851a) && m1916a(aVar)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((((((((((527 + this.f32851a.hashCode()) * 31) + this.f32852b.hashCode()) * 31) + this.f32854d.hashCode()) * 31) + this.f32855e.hashCode()) * 31) + this.f32856f.hashCode()) * 31) + this.f32857g.hashCode()) * 31;
        Proxy proxy = this.f32858h;
        int i = 0;
        int hashCode2 = (hashCode + (proxy != null ? proxy.hashCode() : 0)) * 31;
        SSLSocketFactory sSLSocketFactory = this.f32859i;
        int hashCode3 = (hashCode2 + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
        HostnameVerifier hostnameVerifier = this.f32860j;
        int hashCode4 = (hashCode3 + (hostnameVerifier != null ? hostnameVerifier.hashCode() : 0)) * 31;
        CertificatePinner gVar = this.f32861k;
        if (gVar != null) {
            i = gVar.hashCode();
        }
        return hashCode4 + i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m1916a(Address aVar) {
        return this.f32852b.equals(aVar.f32852b) && this.f32854d.equals(aVar.f32854d) && this.f32855e.equals(aVar.f32855e) && this.f32856f.equals(aVar.f32856f) && this.f32857g.equals(aVar.f32857g) && C6448c.m1639a(this.f32858h, aVar.f32858h) && C6448c.m1639a(this.f32859i, aVar.f32859i) && C6448c.m1639a(this.f32860j, aVar.f32860j) && C6448c.m1639a(this.f32861k, aVar.f32861k) && m1917a().m1006j() == aVar.m1917a().m1006j();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Address{");
        sb.append(this.f32851a.m1007i());
        sb.append(":");
        sb.append(this.f32851a.m1006j());
        if (this.f32858h != null) {
            sb.append(", proxy=");
            sb.append(this.f32858h);
        } else {
            sb.append(", proxySelector=");
            sb.append(this.f32857g);
        }
        sb.append(C1493g.f10008d);
        return sb.toString();
    }
}
