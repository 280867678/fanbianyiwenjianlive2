package tencent.p332jt;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import tencent.p332jt.HttpUrl;
import tencent.p363kt.C3002e;
import tencent.p583s1.outline;

/* renamed from: tencent.jt.e */
/* loaded from: classes.dex */
public final class Address {

    /* renamed from: a */
    public final HttpUrl f12109a;

    /* renamed from: b */
    public final Dns f12110b;

    /* renamed from: c */
    public final SocketFactory f12111c;

    /* renamed from: d */
    public final Authenticator f12112d;

    /* renamed from: e */
    public final List<Protocol> f12113e;

    /* renamed from: f */
    public final List<ConnectionSpec> f12114f;

    /* renamed from: g */
    public final ProxySelector f12115g;
    @Nullable

    /* renamed from: h */
    public final Proxy f12116h;
    @Nullable

    /* renamed from: i */
    public final SSLSocketFactory f12117i;
    @Nullable

    /* renamed from: j */
    public final HostnameVerifier f12118j;
    @Nullable

    /* renamed from: k */
    public final CertificatePinner f12119k;

    public Address(String str, int i, Dns rVar, SocketFactory socketFactory, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable HostnameVerifier hostnameVerifier, @Nullable CertificatePinner kVar, Authenticator fVar, @Nullable Proxy proxy, List<Protocol> list, List<ConnectionSpec> list2, ProxySelector proxySelector) {
        HttpUrl.C2807a aVar = new HttpUrl.C2807a();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            aVar.f12299a = "http";
        } else if (str2.equalsIgnoreCase("https")) {
            aVar.f12299a = "https";
        } else {
            throw new IllegalArgumentException(outline.m3662D("unexpected scheme: ", str2));
        }
        Objects.requireNonNull(str, "host == null");
        String b = C3002e.m7306b(HttpUrl.m7580n(str, 0, str.length(), false));
        if (b != null) {
            aVar.f12302d = b;
            if (i <= 0 || i > 65535) {
                throw new IllegalArgumentException(outline.m3595w("unexpected port: ", i));
            }
            aVar.f12303e = i;
            this.f12109a = aVar.m7573a();
            Objects.requireNonNull(rVar, "dns == null");
            this.f12110b = rVar;
            Objects.requireNonNull(socketFactory, "socketFactory == null");
            this.f12111c = socketFactory;
            Objects.requireNonNull(fVar, "proxyAuthenticator == null");
            this.f12112d = fVar;
            Objects.requireNonNull(list, "protocols == null");
            this.f12113e = C3002e.m7294n(list);
            Objects.requireNonNull(list2, "connectionSpecs == null");
            this.f12114f = C3002e.m7294n(list2);
            Objects.requireNonNull(proxySelector, "proxySelector == null");
            this.f12115g = proxySelector;
            this.f12116h = proxy;
            this.f12117i = sSLSocketFactory;
            this.f12118j = hostnameVerifier;
            this.f12119k = kVar;
            return;
        }
        throw new IllegalArgumentException(outline.m3662D("unexpected host: ", str));
    }

    /* renamed from: a */
    public boolean m7655a(Address eVar) {
        return this.f12110b.equals(eVar.f12110b) && this.f12112d.equals(eVar.f12112d) && this.f12113e.equals(eVar.f12113e) && this.f12114f.equals(eVar.f12114f) && this.f12115g.equals(eVar.f12115g) && Objects.equals(this.f12116h, eVar.f12116h) && Objects.equals(this.f12117i, eVar.f12117i) && Objects.equals(this.f12118j, eVar.f12118j) && Objects.equals(this.f12119k, eVar.f12119k) && this.f12109a.f12294e == eVar.f12109a.f12294e;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof Address) {
            Address eVar = (Address) obj;
            if (this.f12109a.equals(eVar.f12109a) && m7655a(eVar)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.f12110b.hashCode();
        int hashCode2 = this.f12112d.hashCode();
        int hashCode3 = this.f12113e.hashCode();
        int hashCode4 = this.f12114f.hashCode();
        int hashCode5 = this.f12115g.hashCode();
        int hashCode6 = Objects.hashCode(this.f12116h);
        int hashCode7 = Objects.hashCode(this.f12117i);
        int hashCode8 = Objects.hashCode(this.f12118j);
        return Objects.hashCode(this.f12119k) + ((hashCode8 + ((hashCode7 + ((hashCode6 + ((hashCode5 + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + ((this.f12109a.hashCode() + 527) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Address{");
        T.append(this.f12109a.f12293d);
        T.append(":");
        T.append(this.f12109a.f12294e);
        if (this.f12116h != null) {
            T.append(", proxy=");
            T.append(this.f12116h);
        } else {
            T.append(", proxySelector=");
            T.append(this.f12115g);
        }
        T.append("}");
        return T.toString();
    }
}
