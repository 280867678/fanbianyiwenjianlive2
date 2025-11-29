package e;

import d.j.b.d;
import d.m.e;
import e.j0.c;
import e.x;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final x f2948a;

    /* renamed from: b  reason: collision with root package name */
    public final List<b0> f2949b;

    /* renamed from: c  reason: collision with root package name */
    public final List<m> f2950c;

    /* renamed from: d  reason: collision with root package name */
    public final s f2951d;

    /* renamed from: e  reason: collision with root package name */
    public final SocketFactory f2952e;

    /* renamed from: f  reason: collision with root package name */
    public final SSLSocketFactory f2953f;

    /* renamed from: g  reason: collision with root package name */
    public final HostnameVerifier f2954g;
    public final g h;
    public final c i;
    public final Proxy j = null;
    public final ProxySelector k;

    public a(String str, int i, s sVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, g gVar, c cVar, Proxy proxy, List<? extends b0> list, List<m> list2, ProxySelector proxySelector) {
        d.d(str, "uriHost");
        d.d(sVar, "dns");
        d.d(socketFactory, "socketFactory");
        d.d(cVar, "proxyAuthenticator");
        d.d(list, "protocols");
        d.d(list2, "connectionSpecs");
        d.d(proxySelector, "proxySelector");
        this.f2951d = sVar;
        this.f2952e = socketFactory;
        this.f2953f = sSLSocketFactory;
        this.f2954g = hostnameVerifier;
        this.h = gVar;
        this.i = cVar;
        this.k = proxySelector;
        x.a aVar = new x.a();
        String str2 = "https";
        String str3 = sSLSocketFactory != null ? str2 : "http";
        d.d(str3, "scheme");
        boolean z = true;
        if (e.d(str3, "http", true)) {
            str2 = "http";
        } else if (!e.d(str3, str2, true)) {
            throw new IllegalArgumentException(b.a.a.a.a.e("unexpected scheme: ", str3));
        }
        aVar.f3413a = str2;
        d.d(str, "host");
        String U = b.b.a.a.a.U(x.b.d(x.k, str, 0, 0, false, 7));
        if (U != null) {
            aVar.f3416d = U;
            if ((1 > i || 65535 < i) ? false : z) {
                aVar.f3417e = i;
                this.f2948a = aVar.a();
                this.f2949b = c.w(list);
                this.f2950c = c.w(list2);
                return;
            }
            throw new IllegalArgumentException(b.a.a.a.a.b("unexpected port: ", i).toString());
        }
        throw new IllegalArgumentException(b.a.a.a.a.e("unexpected host: ", str));
    }

    public final boolean a(a aVar) {
        d.d(aVar, "that");
        return d.a(this.f2951d, aVar.f2951d) && d.a(this.i, aVar.i) && d.a(this.f2949b, aVar.f2949b) && d.a(this.f2950c, aVar.f2950c) && d.a(this.k, aVar.k) && d.a(this.j, aVar.j) && d.a(this.f2953f, aVar.f2953f) && d.a(this.f2954g, aVar.f2954g) && d.a(this.h, aVar.h) && this.f2948a.f3411f == aVar.f2948a.f3411f;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (d.a(this.f2948a, aVar.f2948a) && a(aVar)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.f2951d.hashCode();
        int hashCode2 = this.i.hashCode();
        int hashCode3 = this.f2949b.hashCode();
        int hashCode4 = this.f2950c.hashCode();
        int hashCode5 = this.k.hashCode();
        int hashCode6 = Objects.hashCode(this.j);
        int hashCode7 = Objects.hashCode(this.f2953f);
        int hashCode8 = Objects.hashCode(this.f2954g);
        return Objects.hashCode(this.h) + ((hashCode8 + ((hashCode7 + ((hashCode6 + ((hashCode5 + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + ((this.f2948a.hashCode() + 527) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        Object obj;
        StringBuilder sb;
        StringBuilder i = b.a.a.a.a.i("Address{");
        i.append(this.f2948a.f3410e);
        i.append(':');
        i.append(this.f2948a.f3411f);
        i.append(", ");
        if (this.j != null) {
            sb = b.a.a.a.a.i("proxy=");
            obj = this.j;
        } else {
            sb = b.a.a.a.a.i("proxySelector=");
            obj = this.k;
        }
        sb.append(obj);
        i.append(sb.toString());
        i.append("}");
        return i.toString();
    }
}
