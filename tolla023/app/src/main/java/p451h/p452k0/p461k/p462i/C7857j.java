package p451h.p452k0.p461k.p462i;

import java.util.List;
import javax.net.ssl.SSLSocket;
import p426f.p440x.p442c.C7603l;
import p451h.EnumC7641b0;

/* renamed from: h.k0.k.i.j */
/* loaded from: classes2.dex */
public final class C7857j implements AbstractC7859k {

    /* renamed from: a */
    private AbstractC7859k f30869a;

    /* renamed from: b */
    private final AbstractC7858a f30870b;

    /* renamed from: h.k0.k.i.j$a */
    /* loaded from: classes2.dex */
    public interface AbstractC7858a {
        /* renamed from: a */
        boolean mo981a(SSLSocket sSLSocket);

        /* renamed from: b */
        AbstractC7859k mo980b(SSLSocket sSLSocket);
    }

    public C7857j(AbstractC7858a abstractC7858a) {
        C7603l.m1980e(abstractC7858a, "socketAdapterFactory");
        this.f30870b = abstractC7858a;
    }

    /* renamed from: e */
    private final synchronized AbstractC7859k m982e(SSLSocket sSLSocket) {
        if (this.f30869a == null && this.f30870b.mo981a(sSLSocket)) {
            this.f30869a = this.f30870b.mo980b(sSLSocket);
        }
        return this.f30869a;
    }

    @Override // p451h.p452k0.p461k.p462i.AbstractC7859k
    /* renamed from: a */
    public boolean mo979a(SSLSocket sSLSocket) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        return this.f30870b.mo981a(sSLSocket);
    }

    @Override // p451h.p452k0.p461k.p462i.AbstractC7859k
    /* renamed from: b */
    public boolean mo978b() {
        return true;
    }

    @Override // p451h.p452k0.p461k.p462i.AbstractC7859k
    /* renamed from: c */
    public String mo977c(SSLSocket sSLSocket) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        AbstractC7859k m982e = m982e(sSLSocket);
        if (m982e != null) {
            return m982e.mo977c(sSLSocket);
        }
        return null;
    }

    @Override // p451h.p452k0.p461k.p462i.AbstractC7859k
    /* renamed from: d */
    public void mo976d(SSLSocket sSLSocket, String str, List<? extends EnumC7641b0> list) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        C7603l.m1980e(list, "protocols");
        AbstractC7859k m982e = m982e(sSLSocket);
        if (m982e != null) {
            m982e.mo976d(sSLSocket, str, list);
        }
    }
}
