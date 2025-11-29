package p446h.p447i0.p456k.p457i;

import java.util.List;
import javax.net.ssl.SSLSocket;
import p421f.p435x.p437c.C7261l;
import p446h.EnumC7298b0;

/* renamed from: h.i0.k.i.j */
/* loaded from: classes2.dex */
public final class C7509j implements AbstractC7511k {

    /* renamed from: a */
    private AbstractC7511k f30106a;

    /* renamed from: b */
    private final AbstractC7510a f30107b;

    /* renamed from: h.i0.k.i.j$a */
    /* loaded from: classes2.dex */
    public interface AbstractC7510a {
        /* renamed from: a */
        boolean mo881a(SSLSocket sSLSocket);

        /* renamed from: b */
        AbstractC7511k mo880b(SSLSocket sSLSocket);
    }

    public C7509j(AbstractC7510a abstractC7510a) {
        C7261l.m1863e(abstractC7510a, "socketAdapterFactory");
        this.f30107b = abstractC7510a;
    }

    /* renamed from: e */
    private final synchronized AbstractC7511k m882e(SSLSocket sSLSocket) {
        if (this.f30106a == null && this.f30107b.mo881a(sSLSocket)) {
            this.f30106a = this.f30107b.mo880b(sSLSocket);
        }
        return this.f30106a;
    }

    @Override // p446h.p447i0.p456k.p457i.AbstractC7511k
    /* renamed from: a */
    public boolean mo879a(SSLSocket sSLSocket) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        return this.f30107b.mo881a(sSLSocket);
    }

    @Override // p446h.p447i0.p456k.p457i.AbstractC7511k
    /* renamed from: b */
    public boolean mo878b() {
        return true;
    }

    @Override // p446h.p447i0.p456k.p457i.AbstractC7511k
    /* renamed from: c */
    public String mo877c(SSLSocket sSLSocket) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        AbstractC7511k m882e = m882e(sSLSocket);
        if (m882e != null) {
            return m882e.mo877c(sSLSocket);
        }
        return null;
    }

    @Override // p446h.p447i0.p456k.p457i.AbstractC7511k
    /* renamed from: d */
    public void mo876d(SSLSocket sSLSocket, String str, List<? extends EnumC7298b0> list) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        C7261l.m1863e(list, "protocols");
        AbstractC7511k m882e = m882e(sSLSocket);
        if (m882e != null) {
            m882e.mo876d(sSLSocket, str, list);
        }
    }
}
