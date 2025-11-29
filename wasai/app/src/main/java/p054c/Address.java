package p054c;

import com.tencent.qcloud.core.http.HttpConstants;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import p054c.HttpUrl;
import p054c.p055a.Util;

/* renamed from: c.a */
/* loaded from: classes.dex */
public final class Address {

    /* renamed from: a */
    final HttpUrl f4414a;

    /* renamed from: b */
    final Dns f4415b;

    /* renamed from: c */
    final SocketFactory f4416c;

    /* renamed from: d */
    final Authenticator f4417d;

    /* renamed from: e */
    final List<Protocol> f4418e;

    /* renamed from: f */
    final List<ConnectionSpec> f4419f;

    /* renamed from: g */
    final ProxySelector f4420g;
    @Nullable

    /* renamed from: h */
    final Proxy f4421h;
    @Nullable

    /* renamed from: i */
    final SSLSocketFactory f4422i;
    @Nullable

    /* renamed from: j */
    final HostnameVerifier f4423j;
    @Nullable

    /* renamed from: k */
    final CertificatePinner f4424k;

    public Address(String str, int i, Dns oVar, SocketFactory socketFactory, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable HostnameVerifier hostnameVerifier, @Nullable CertificatePinner gVar, Authenticator bVar, @Nullable Proxy proxy, List<Protocol> list, List<ConnectionSpec> list2, ProxySelector proxySelector) {
        this.f4414a = new HttpUrl.C0893a().m20997a(sSLSocketFactory != null ? HttpConstants.Scheme.HTTPS : "http").m20982d(str).m20999a(i).m20986c();
        if (oVar != null) {
            this.f4415b = oVar;
            if (socketFactory != null) {
                this.f4416c = socketFactory;
                if (bVar != null) {
                    this.f4417d = bVar;
                    if (list != null) {
                        this.f4418e = Util.m21467a(list);
                        if (list2 != null) {
                            this.f4419f = Util.m21467a(list2);
                            if (proxySelector != null) {
                                this.f4420g = proxySelector;
                                this.f4421h = proxy;
                                this.f4422i = sSLSocketFactory;
                                this.f4423j = hostnameVerifier;
                                this.f4424k = gVar;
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
    public HttpUrl m21575a() {
        return this.f4414a;
    }

    /* renamed from: b */
    public Dns m21573b() {
        return this.f4415b;
    }

    /* renamed from: c */
    public SocketFactory m21572c() {
        return this.f4416c;
    }

    /* renamed from: d */
    public Authenticator m21571d() {
        return this.f4417d;
    }

    /* renamed from: e */
    public List<Protocol> m21570e() {
        return this.f4418e;
    }

    /* renamed from: f */
    public List<ConnectionSpec> m21569f() {
        return this.f4419f;
    }

    /* renamed from: g */
    public ProxySelector m21568g() {
        return this.f4420g;
    }

    @Nullable
    /* renamed from: h */
    public Proxy m21567h() {
        return this.f4421h;
    }

    @Nullable
    /* renamed from: i */
    public SSLSocketFactory m21566i() {
        return this.f4422i;
    }

    @Nullable
    /* renamed from: j */
    public HostnameVerifier m21565j() {
        return this.f4423j;
    }

    @Nullable
    /* renamed from: k */
    public CertificatePinner m21564k() {
        return this.f4424k;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof Address) {
            Address aVar = (Address) obj;
            if (this.f4414a.equals(aVar.f4414a) && m21574a(aVar)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((((((((((527 + this.f4414a.hashCode()) * 31) + this.f4415b.hashCode()) * 31) + this.f4417d.hashCode()) * 31) + this.f4418e.hashCode()) * 31) + this.f4419f.hashCode()) * 31) + this.f4420g.hashCode()) * 31;
        Proxy proxy = this.f4421h;
        int i = 0;
        int hashCode2 = (hashCode + (proxy != null ? proxy.hashCode() : 0)) * 31;
        SSLSocketFactory sSLSocketFactory = this.f4422i;
        int hashCode3 = (hashCode2 + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
        HostnameVerifier hostnameVerifier = this.f4423j;
        int hashCode4 = (hashCode3 + (hostnameVerifier != null ? hostnameVerifier.hashCode() : 0)) * 31;
        CertificatePinner gVar = this.f4424k;
        if (gVar != null) {
            i = gVar.hashCode();
        }
        return hashCode4 + i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m21574a(Address aVar) {
        return this.f4415b.equals(aVar.f4415b) && this.f4417d.equals(aVar.f4417d) && this.f4418e.equals(aVar.f4418e) && this.f4419f.equals(aVar.f4419f) && this.f4420g.equals(aVar.f4420g) && Util.m21477a(this.f4421h, aVar.f4421h) && Util.m21477a(this.f4422i, aVar.f4422i) && Util.m21477a(this.f4423j, aVar.f4423j) && Util.m21477a(this.f4424k, aVar.f4424k) && m21575a().m21008h() == aVar.m21575a().m21008h();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Address{");
        sb.append(this.f4414a.m21009g());
        sb.append(":");
        sb.append(this.f4414a.m21008h());
        if (this.f4421h != null) {
            sb.append(", proxy=");
            sb.append(this.f4421h);
        } else {
            sb.append(", proxySelector=");
            sb.append(this.f4420g);
        }
        sb.append("}");
        return sb.toString();
    }
}
