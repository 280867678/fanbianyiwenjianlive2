package p446h.p447i0.p456k.p457i;

import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.EnumC7298b0;
import p446h.p447i0.p456k.C7479d;
import p446h.p447i0.p456k.C7489h;
import p446h.p447i0.p456k.p457i.C7509j;

/* renamed from: h.i0.k.i.i */
/* loaded from: classes2.dex */
public final class C7506i implements AbstractC7511k {

    /* renamed from: b */
    public static final C7508b f30105b = new C7508b(null);

    /* renamed from: a */
    private static final C7509j.AbstractC7510a f30104a = new C7507a();

    /* renamed from: h.i0.k.i.i$a */
    /* loaded from: classes2.dex */
    public static final class C7507a implements C7509j.AbstractC7510a {
        C7507a() {
        }

        @Override // p446h.p447i0.p456k.p457i.C7509j.AbstractC7510a
        /* renamed from: a */
        public boolean mo881a(SSLSocket sSLSocket) {
            C7261l.m1863e(sSLSocket, "sslSocket");
            return C7479d.f30062e.m940c() && Conscrypt.isConscrypt(sSLSocket);
        }

        @Override // p446h.p447i0.p456k.p457i.C7509j.AbstractC7510a
        /* renamed from: b */
        public AbstractC7511k mo880b(SSLSocket sSLSocket) {
            C7261l.m1863e(sSLSocket, "sslSocket");
            return new C7506i();
        }
    }

    /* renamed from: h.i0.k.i.i$b */
    /* loaded from: classes2.dex */
    public static final class C7508b {
        private C7508b() {
        }

        public /* synthetic */ C7508b(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final C7509j.AbstractC7510a m883a() {
            return C7506i.f30104a;
        }
    }

    @Override // p446h.p447i0.p456k.p457i.AbstractC7511k
    /* renamed from: a */
    public boolean mo879a(SSLSocket sSLSocket) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // p446h.p447i0.p456k.p457i.AbstractC7511k
    /* renamed from: b */
    public boolean mo878b() {
        return C7479d.f30062e.m940c();
    }

    @Override // p446h.p447i0.p456k.p457i.AbstractC7511k
    /* renamed from: c */
    public String mo877c(SSLSocket sSLSocket) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        if (mo879a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // p446h.p447i0.p456k.p457i.AbstractC7511k
    /* renamed from: d */
    public void mo876d(SSLSocket sSLSocket, String str, List<? extends EnumC7298b0> list) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        C7261l.m1863e(list, "protocols");
        if (mo879a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            Object[] array = C7489h.f30081c.m913b(list).toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) array);
        }
    }
}
