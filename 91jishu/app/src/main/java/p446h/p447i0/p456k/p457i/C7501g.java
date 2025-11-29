package p446h.p447i0.p456k.p457i;

import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.EnumC7298b0;
import p446h.p447i0.p456k.C7477c;
import p446h.p447i0.p456k.C7489h;
import p446h.p447i0.p456k.p457i.C7509j;

/* renamed from: h.i0.k.i.g */
/* loaded from: classes2.dex */
public final class C7501g implements AbstractC7511k {

    /* renamed from: b */
    public static final C7503b f30099b = new C7503b(null);

    /* renamed from: a */
    private static final C7509j.AbstractC7510a f30098a = new C7502a();

    /* renamed from: h.i0.k.i.g$a */
    /* loaded from: classes2.dex */
    public static final class C7502a implements C7509j.AbstractC7510a {
        C7502a() {
        }

        @Override // p446h.p447i0.p456k.p457i.C7509j.AbstractC7510a
        /* renamed from: a */
        public boolean mo881a(SSLSocket sSLSocket) {
            C7261l.m1863e(sSLSocket, "sslSocket");
            return C7477c.f30059e.m944b() && (sSLSocket instanceof BCSSLSocket);
        }

        @Override // p446h.p447i0.p456k.p457i.C7509j.AbstractC7510a
        /* renamed from: b */
        public AbstractC7511k mo880b(SSLSocket sSLSocket) {
            C7261l.m1863e(sSLSocket, "sslSocket");
            return new C7501g();
        }
    }

    /* renamed from: h.i0.k.i.g$b */
    /* loaded from: classes2.dex */
    public static final class C7503b {
        private C7503b() {
        }

        public /* synthetic */ C7503b(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final C7509j.AbstractC7510a m888a() {
            return C7501g.f30098a;
        }
    }

    @Override // p446h.p447i0.p456k.p457i.AbstractC7511k
    /* renamed from: a */
    public boolean mo879a(SSLSocket sSLSocket) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        return sSLSocket instanceof BCSSLSocket;
    }

    @Override // p446h.p447i0.p456k.p457i.AbstractC7511k
    /* renamed from: b */
    public boolean mo878b() {
        return C7477c.f30059e.m944b();
    }

    @Override // p446h.p447i0.p456k.p457i.AbstractC7511k
    /* renamed from: c */
    public String mo877c(SSLSocket sSLSocket) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol != null && (applicationProtocol.hashCode() != 0 || !applicationProtocol.equals(""))) {
            return applicationProtocol;
        }
        return null;
    }

    @Override // p446h.p447i0.p456k.p457i.AbstractC7511k
    /* renamed from: d */
    public void mo876d(SSLSocket sSLSocket, String str, List<? extends EnumC7298b0> list) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        C7261l.m1863e(list, "protocols");
        if (mo879a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            C7261l.m1864d(parameters, "sslParameters");
            Object[] array = C7489h.f30081c.m913b(list).toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            parameters.setApplicationProtocols((String[]) array);
            bCSSLSocket.setParameters(parameters);
        }
    }
}
