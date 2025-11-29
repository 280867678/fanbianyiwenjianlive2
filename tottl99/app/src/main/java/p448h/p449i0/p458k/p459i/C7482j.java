package p448h.p449i0.p458k.p459i;

import java.util.List;
import javax.net.ssl.SSLSocket;
import p423f.p437x.p439c.C7234l;
import p448h.EnumC7271b0;

/* renamed from: h.i0.k.i.j */
/* loaded from: classes2.dex */
public final class C7482j implements AbstractC7484k {

    /* renamed from: a */
    private AbstractC7484k f27257a;

    /* renamed from: b */
    private final AbstractC7483a f27258b;

    /* renamed from: h.i0.k.i.j$a */
    /* loaded from: classes2.dex */
    public interface AbstractC7483a {
        /* renamed from: a */
        boolean mo25785a(SSLSocket sSLSocket);

        /* renamed from: b */
        AbstractC7484k mo25786b(SSLSocket sSLSocket);
    }

    public C7482j(AbstractC7483a abstractC7483a) {
        C7234l.m30617e(abstractC7483a, "socketAdapterFactory");
        this.f27258b = abstractC7483a;
    }

    /* renamed from: e */
    private final synchronized AbstractC7484k m31777e(SSLSocket sSLSocket) {
        if (this.f27257a == null && this.f27258b.mo25785a(sSLSocket)) {
            this.f27257a = this.f27258b.mo25786b(sSLSocket);
        }
        return this.f27257a;
    }

    @Override // p448h.p449i0.p458k.p459i.AbstractC7484k
    /* renamed from: a */
    public boolean mo25768a(SSLSocket sSLSocket) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        return this.f27258b.mo25785a(sSLSocket);
    }

    @Override // p448h.p449i0.p458k.p459i.AbstractC7484k
    /* renamed from: b */
    public boolean mo25769b() {
        return true;
    }

    @Override // p448h.p449i0.p458k.p459i.AbstractC7484k
    /* renamed from: c */
    public String mo25770c(SSLSocket sSLSocket) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        AbstractC7484k m31777e = m31777e(sSLSocket);
        if (m31777e != null) {
            return m31777e.mo25770c(sSLSocket);
        }
        return null;
    }

    @Override // p448h.p449i0.p458k.p459i.AbstractC7484k
    /* renamed from: d */
    public void mo25771d(SSLSocket sSLSocket, String str, List<? extends EnumC7271b0> list) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        C7234l.m30617e(list, "protocols");
        AbstractC7484k m31777e = m31777e(sSLSocket);
        if (m31777e != null) {
            m31777e.mo25771d(sSLSocket, str, list);
        }
    }
}
