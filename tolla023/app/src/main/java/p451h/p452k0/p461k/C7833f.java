package p451h.p452k0.p461k;

import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import p426f.p429c0.C7463o;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.EnumC7641b0;

/* renamed from: h.k0.k.f */
/* loaded from: classes2.dex */
public class C7833f extends C7837h {

    /* renamed from: d */
    private static final boolean f30837d;

    /* renamed from: e */
    public static final C7834a f30838e = new C7834a(null);

    /* renamed from: h.k0.k.f$a */
    /* loaded from: classes2.dex */
    public static final class C7834a {
        private C7834a() {
        }

        public /* synthetic */ C7834a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final C7833f m1035a() {
            if (m1034b()) {
                return new C7833f();
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m1034b() {
            return C7833f.f30837d;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
        if (r1.intValue() >= 9) goto L9;
     */
    static {
        Integer num = null;
        String property = System.getProperty("java.specification.version");
        if (property != null) {
            num = C7463o.m2276i(property);
        }
        boolean z = true;
        if (num == null) {
            try {
                SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]);
            } catch (NoSuchMethodException unused) {
                z = false;
                f30837d = z;
            }
        }
        f30837d = z;
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: e */
    public void mo1026e(SSLSocket sSLSocket, String str, List<EnumC7641b0> list) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        C7603l.m1980e(list, "protocols");
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        List<String> m1013b = C7837h.f30844c.m1013b(list);
        C7603l.m1981d(sSLParameters, "sslParameters");
        Object[] array = m1013b.toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        sSLParameters.setApplicationProtocols((String[]) array);
        sSLSocket.setSSLParameters(sSLParameters);
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: h */
    public String mo1023h(SSLSocket sSLSocket) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        try {
            String applicationProtocol = sSLSocket.getApplicationProtocol();
            if (applicationProtocol == null) {
                return null;
            }
            if (applicationProtocol.hashCode() == 0) {
                if (applicationProtocol.equals("")) {
                    return null;
                }
            }
            return applicationProtocol;
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }
}
