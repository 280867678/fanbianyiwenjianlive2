package okhttp3;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.HttpUrl;
import okhttp3.internal.Util;

/* loaded from: classes3.dex */
public final class Address {

    /* renamed from: a */
    public final HttpUrl f41260a;

    /* renamed from: b */
    public final Dns f41261b;

    /* renamed from: c */
    public final SocketFactory f41262c;

    /* renamed from: d */
    public final Authenticator f41263d;

    /* renamed from: e */
    public final List<Protocol> f41264e;

    /* renamed from: f */
    public final List<ConnectionSpec> f41265f;

    /* renamed from: g */
    public final ProxySelector f41266g;

    /* renamed from: h */
    public final Proxy f41267h;

    /* renamed from: i */
    public final SSLSocketFactory f41268i;

    /* renamed from: j */
    public final HostnameVerifier f41269j;

    /* renamed from: k */
    public final CertificatePinner f41270k;

    public Address(String str, int i, Dns dns, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, CertificatePinner certificatePinner, Authenticator authenticator, Proxy proxy, List<Protocol> list, List<ConnectionSpec> list2, ProxySelector proxySelector) {
        this.f41260a = new HttpUrl.Builder().m3236f(sSLSocketFactory != null ? "https" : "http").m3247b(str).m3254a(i).m3255a();
        if (dns != null) {
            this.f41261b = dns;
            if (socketFactory != null) {
                this.f41262c = socketFactory;
                if (authenticator != null) {
                    this.f41263d = authenticator;
                    if (list != null) {
                        this.f41264e = Util.m3055a(list);
                        if (list2 != null) {
                            this.f41265f = Util.m3055a(list2);
                            if (proxySelector != null) {
                                this.f41266g = proxySelector;
                                this.f41267h = proxy;
                                this.f41268i = sSLSocketFactory;
                                this.f41269j = hostnameVerifier;
                                this.f41270k = certificatePinner;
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
    public CertificatePinner m3437a() {
        return this.f41270k;
    }

    /* renamed from: b */
    public List<ConnectionSpec> m3435b() {
        return this.f41265f;
    }

    /* renamed from: c */
    public Dns m3434c() {
        return this.f41261b;
    }

    /* renamed from: d */
    public HostnameVerifier m3433d() {
        return this.f41269j;
    }

    /* renamed from: e */
    public List<Protocol> m3432e() {
        return this.f41264e;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Address) {
            Address address = (Address) obj;
            if (this.f41260a.equals(address.f41260a) && m3436a(address)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public Proxy m3431f() {
        return this.f41267h;
    }

    /* renamed from: g */
    public Authenticator m3430g() {
        return this.f41263d;
    }

    /* renamed from: h */
    public ProxySelector m3429h() {
        return this.f41266g;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.f41260a.hashCode()) * 31) + this.f41261b.hashCode()) * 31) + this.f41263d.hashCode()) * 31) + this.f41264e.hashCode()) * 31) + this.f41265f.hashCode()) * 31) + this.f41266g.hashCode()) * 31) + Objects.hashCode(this.f41267h)) * 31) + Objects.hashCode(this.f41268i)) * 31) + Objects.hashCode(this.f41269j)) * 31) + Objects.hashCode(this.f41270k);
    }

    /* renamed from: i */
    public SocketFactory m3428i() {
        return this.f41262c;
    }

    /* renamed from: j */
    public SSLSocketFactory m3427j() {
        return this.f41268i;
    }

    /* renamed from: k */
    public HttpUrl m3426k() {
        return this.f41260a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Address{");
        sb.append(this.f41260a.m3264g());
        sb.append(":");
        sb.append(this.f41260a.m3260k());
        if (this.f41267h != null) {
            sb.append(", proxy=");
            sb.append(this.f41267h);
        } else {
            sb.append(", proxySelector=");
            sb.append(this.f41266g);
        }
        sb.append("}");
        return sb.toString();
    }

    /* renamed from: a */
    public boolean m3436a(Address address) {
        return this.f41261b.equals(address.f41261b) && this.f41263d.equals(address.f41263d) && this.f41264e.equals(address.f41264e) && this.f41265f.equals(address.f41265f) && this.f41266g.equals(address.f41266g) && Objects.equals(this.f41267h, address.f41267h) && Objects.equals(this.f41268i, address.f41268i) && Objects.equals(this.f41269j, address.f41269j) && Objects.equals(this.f41270k, address.f41270k) && m3426k().m3260k() == address.m3426k().m3260k();
    }
}
