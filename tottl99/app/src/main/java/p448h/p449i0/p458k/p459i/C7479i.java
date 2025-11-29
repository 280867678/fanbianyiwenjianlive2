package p448h.p449i0.p458k.p459i;

import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.EnumC7271b0;
import p448h.p449i0.p458k.C7452d;
import p448h.p449i0.p458k.C7462h;
import p448h.p449i0.p458k.p459i.C7482j;

/* renamed from: h.i0.k.i.i */
/* loaded from: classes2.dex */
public final class C7479i implements AbstractC7484k {

    /* renamed from: b */
    public static final C7481b f27256b = new C7481b(null);

    /* renamed from: a */
    private static final C7482j.AbstractC7483a f27255a = new C7480a();

    /* renamed from: h.i0.k.i.i$a */
    /* loaded from: classes2.dex */
    public static final class C7480a implements C7482j.AbstractC7483a {
        C7480a() {
        }

        @Override // p448h.p449i0.p458k.p459i.C7482j.AbstractC7483a
        /* renamed from: a */
        public boolean mo25785a(SSLSocket sSLSocket) {
            C7234l.m30617e(sSLSocket, "sslSocket");
            return C7452d.f27213e.mo25751c() && Conscrypt.isConscrypt(sSLSocket);
        }

        @Override // p448h.p449i0.p458k.p459i.C7482j.AbstractC7483a
        /* renamed from: b */
        public AbstractC7484k mo25786b(SSLSocket sSLSocket) {
            C7234l.m30617e(sSLSocket, "sslSocket");
            return new C7479i();
        }
    }

    /* renamed from: h.i0.k.i.i$b */
    /* loaded from: classes2.dex */
    public static final class C7481b {
        private C7481b() {
        }

        public /* synthetic */ C7481b(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final C7482j.AbstractC7483a mo25791a() {
            return C7479i.f27255a;
        }
    }

    @Override // p448h.p449i0.p458k.p459i.AbstractC7484k
    /* renamed from: a */
    public boolean mo25768a(SSLSocket sSLSocket) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // p448h.p449i0.p458k.p459i.AbstractC7484k
    /* renamed from: b */
    public boolean mo25769b() {
        return C7452d.f27213e.mo25751c();
    }

    @Override // p448h.p449i0.p458k.p459i.AbstractC7484k
    /* renamed from: c */
    public String mo25770c(SSLSocket sSLSocket) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        if (mo25768a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // p448h.p449i0.p458k.p459i.AbstractC7484k
    /* renamed from: d */
    public void mo25771d(SSLSocket sSLSocket, String str, List<? extends EnumC7271b0> list) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        C7234l.m30617e(list, "protocols");
        if (mo25768a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            Object[] array = C7462h.f27232c.mo25764b(list).toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) array);
        }
    }
}
