package p451h.p452k0.p461k.p462i;

import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.EnumC7641b0;
import p451h.p452k0.p461k.C7827d;
import p451h.p452k0.p461k.C7837h;
import p451h.p452k0.p461k.p462i.C7857j;

/* renamed from: h.k0.k.i.i */
/* loaded from: classes2.dex */
public final class C7854i implements AbstractC7859k {

    /* renamed from: b */
    public static final C7856b f30868b = new C7856b(null);

    /* renamed from: a */
    private static final C7857j.AbstractC7858a f30867a = new C7855a();

    /* renamed from: h.k0.k.i.i$a */
    /* loaded from: classes2.dex */
    public static final class C7855a implements C7857j.AbstractC7858a {
        C7855a() {
        }

        @Override // p451h.p452k0.p461k.p462i.C7857j.AbstractC7858a
        /* renamed from: a */
        public boolean mo981a(SSLSocket sSLSocket) {
            C7603l.m1980e(sSLSocket, "sslSocket");
            return C7827d.f30825e.m1040c() && Conscrypt.isConscrypt(sSLSocket);
        }

        @Override // p451h.p452k0.p461k.p462i.C7857j.AbstractC7858a
        /* renamed from: b */
        public AbstractC7859k mo980b(SSLSocket sSLSocket) {
            C7603l.m1980e(sSLSocket, "sslSocket");
            return new C7854i();
        }
    }

    /* renamed from: h.k0.k.i.i$b */
    /* loaded from: classes2.dex */
    public static final class C7856b {
        private C7856b() {
        }

        public /* synthetic */ C7856b(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final C7857j.AbstractC7858a m983a() {
            return C7854i.f30867a;
        }
    }

    @Override // p451h.p452k0.p461k.p462i.AbstractC7859k
    /* renamed from: a */
    public boolean mo979a(SSLSocket sSLSocket) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // p451h.p452k0.p461k.p462i.AbstractC7859k
    /* renamed from: b */
    public boolean mo978b() {
        return C7827d.f30825e.m1040c();
    }

    @Override // p451h.p452k0.p461k.p462i.AbstractC7859k
    /* renamed from: c */
    public String mo977c(SSLSocket sSLSocket) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        if (mo979a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // p451h.p452k0.p461k.p462i.AbstractC7859k
    /* renamed from: d */
    public void mo976d(SSLSocket sSLSocket, String str, List<? extends EnumC7641b0> list) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        C7603l.m1980e(list, "protocols");
        if (mo979a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            Object[] array = C7837h.f30844c.m1013b(list).toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) array);
        }
    }
}
