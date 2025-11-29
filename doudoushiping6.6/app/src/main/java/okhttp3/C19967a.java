package okhttp3;

import com.alipay.sdk.util.C2794j;
import com.xiaomi.mipush.sdk.C16737c;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.C20156v;
import okhttp3.internal.C20026c;

/* renamed from: okhttp3.a */
/* loaded from: classes3.dex */
public final class C19967a {

    /* renamed from: a */
    final C20156v f61318a;

    /* renamed from: b */
    final AbstractC20145q f61319b;

    /* renamed from: c */
    final SocketFactory f61320c;

    /* renamed from: d */
    final AbstractC19987b f61321d;

    /* renamed from: e */
    final List<Protocol> f61322e;

    /* renamed from: f */
    final List<C20135l> f61323f;

    /* renamed from: g */
    final ProxySelector f61324g;
    @Nullable

    /* renamed from: h */
    final Proxy f61325h;
    @Nullable

    /* renamed from: i */
    final SSLSocketFactory f61326i;
    @Nullable

    /* renamed from: j */
    final HostnameVerifier f61327j;
    @Nullable

    /* renamed from: k */
    final C20002g f61328k;

    public C19967a(String str, int i, AbstractC20145q qVar, SocketFactory socketFactory, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable HostnameVerifier hostnameVerifier, @Nullable C20002g gVar, AbstractC19987b bVar, @Nullable Proxy proxy, List<Protocol> list, List<C20135l> list2, ProxySelector proxySelector) {
        this.f61318a = new C20156v.C20157a().m7674a(sSLSocketFactory != null ? "https" : "http").m7652f(str).m7676a(i).m7662c();
        if (qVar != null) {
            this.f61319b = qVar;
            if (socketFactory != null) {
                this.f61320c = socketFactory;
                if (bVar != null) {
                    this.f61321d = bVar;
                    if (list != null) {
                        this.f61322e = C20026c.m8319a(list);
                        if (list2 != null) {
                            this.f61323f = C20026c.m8319a(list2);
                            if (proxySelector != null) {
                                this.f61324g = proxySelector;
                                this.f61325h = proxy;
                                this.f61326i = sSLSocketFactory;
                                this.f61327j = hostnameVerifier;
                                this.f61328k = gVar;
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
    public C20156v m8597a() {
        return this.f61318a;
    }

    /* renamed from: b */
    public AbstractC20145q m8595b() {
        return this.f61319b;
    }

    /* renamed from: c */
    public SocketFactory m8594c() {
        return this.f61320c;
    }

    /* renamed from: d */
    public AbstractC19987b m8593d() {
        return this.f61321d;
    }

    /* renamed from: e */
    public List<Protocol> m8592e() {
        return this.f61322e;
    }

    /* renamed from: f */
    public List<C20135l> m8591f() {
        return this.f61323f;
    }

    /* renamed from: g */
    public ProxySelector m8590g() {
        return this.f61324g;
    }

    @Nullable
    /* renamed from: h */
    public Proxy m8589h() {
        return this.f61325h;
    }

    @Nullable
    /* renamed from: i */
    public SSLSocketFactory m8588i() {
        return this.f61326i;
    }

    @Nullable
    /* renamed from: j */
    public HostnameVerifier m8587j() {
        return this.f61327j;
    }

    @Nullable
    /* renamed from: k */
    public C20002g m8586k() {
        return this.f61328k;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof C19967a) {
            C19967a aVar = (C19967a) obj;
            if (this.f61318a.equals(aVar.f61318a) && m8596a(aVar)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((((((((((527 + this.f61318a.hashCode()) * 31) + this.f61319b.hashCode()) * 31) + this.f61321d.hashCode()) * 31) + this.f61322e.hashCode()) * 31) + this.f61323f.hashCode()) * 31) + this.f61324g.hashCode()) * 31;
        Proxy proxy = this.f61325h;
        int i = 0;
        int hashCode2 = (hashCode + (proxy != null ? proxy.hashCode() : 0)) * 31;
        SSLSocketFactory sSLSocketFactory = this.f61326i;
        int hashCode3 = (hashCode2 + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
        HostnameVerifier hostnameVerifier = this.f61327j;
        int hashCode4 = (hashCode3 + (hostnameVerifier != null ? hostnameVerifier.hashCode() : 0)) * 31;
        C20002g gVar = this.f61328k;
        if (gVar != null) {
            i = gVar.hashCode();
        }
        return hashCode4 + i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m8596a(C19967a aVar) {
        return this.f61319b.equals(aVar.f61319b) && this.f61321d.equals(aVar.f61321d) && this.f61322e.equals(aVar.f61322e) && this.f61323f.equals(aVar.f61323f) && this.f61324g.equals(aVar.f61324g) && C20026c.m8334a(this.f61325h, aVar.f61325h) && C20026c.m8334a(this.f61326i, aVar.f61326i) && C20026c.m8334a(this.f61327j, aVar.f61327j) && C20026c.m8334a(this.f61328k, aVar.f61328k) && m8597a().m7691j() == aVar.m8597a().m7691j();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Address{");
        sb.append(this.f61318a.m7692i());
        sb.append(C16737c.f52579I);
        sb.append(this.f61318a.m7691j());
        if (this.f61325h != null) {
            sb.append(", proxy=");
            sb.append(this.f61325h);
        } else {
            sb.append(", proxySelector=");
            sb.append(this.f61324g);
        }
        sb.append(C2794j.f5766d);
        return sb.toString();
    }
}
