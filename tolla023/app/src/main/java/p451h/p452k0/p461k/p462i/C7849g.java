package p451h.p452k0.p461k.p462i;

import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.EnumC7641b0;
import p451h.p452k0.p461k.C7825c;
import p451h.p452k0.p461k.C7837h;
import p451h.p452k0.p461k.p462i.C7857j;

/* renamed from: h.k0.k.i.g */
/* loaded from: classes2.dex */
public final class C7849g implements AbstractC7859k {

    /* renamed from: b */
    public static final C7851b f30862b = new C7851b(null);

    /* renamed from: a */
    private static final C7857j.AbstractC7858a f30861a = new C7850a();

    /* renamed from: h.k0.k.i.g$a */
    /* loaded from: classes2.dex */
    public static final class C7850a implements C7857j.AbstractC7858a {
        C7850a() {
        }

        @Override // p451h.p452k0.p461k.p462i.C7857j.AbstractC7858a
        /* renamed from: a */
        public boolean mo981a(SSLSocket sSLSocket) {
            C7603l.m1980e(sSLSocket, "sslSocket");
            return C7825c.f30822e.m1044b() && (sSLSocket instanceof BCSSLSocket);
        }

        @Override // p451h.p452k0.p461k.p462i.C7857j.AbstractC7858a
        /* renamed from: b */
        public AbstractC7859k mo980b(SSLSocket sSLSocket) {
            C7603l.m1980e(sSLSocket, "sslSocket");
            return new C7849g();
        }
    }

    /* renamed from: h.k0.k.i.g$b */
    /* loaded from: classes2.dex */
    public static final class C7851b {
        private C7851b() {
        }

        public /* synthetic */ C7851b(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final C7857j.AbstractC7858a m988a() {
            return C7849g.f30861a;
        }
    }

    @Override // p451h.p452k0.p461k.p462i.AbstractC7859k
    /* renamed from: a */
    public boolean mo979a(SSLSocket sSLSocket) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        return sSLSocket instanceof BCSSLSocket;
    }

    @Override // p451h.p452k0.p461k.p462i.AbstractC7859k
    /* renamed from: b */
    public boolean mo978b() {
        return C7825c.f30822e.m1044b();
    }

    @Override // p451h.p452k0.p461k.p462i.AbstractC7859k
    /* renamed from: c */
    public String mo977c(SSLSocket sSLSocket) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol != null && (applicationProtocol.hashCode() != 0 || !applicationProtocol.equals(""))) {
            return applicationProtocol;
        }
        return null;
    }

    @Override // p451h.p452k0.p461k.p462i.AbstractC7859k
    /* renamed from: d */
    public void mo976d(SSLSocket sSLSocket, String str, List<? extends EnumC7641b0> list) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        C7603l.m1980e(list, "protocols");
        if (mo979a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            C7603l.m1981d(parameters, "sslParameters");
            Object[] array = C7837h.f30844c.m1013b(list).toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            parameters.setApplicationProtocols((String[]) array);
            bCSSLSocket.setParameters(parameters);
        }
    }
}
