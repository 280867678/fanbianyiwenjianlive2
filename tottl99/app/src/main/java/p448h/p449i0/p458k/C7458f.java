package p448h.p449i0.p458k;

import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import p423f.p426c0.C7094o;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.EnumC7271b0;

/* renamed from: h.i0.k.f */
/* loaded from: classes2.dex */
public class C7458f extends C7462h {

    /* renamed from: d */
    private static final boolean f27225d;

    /* renamed from: e */
    public static final C7459a f27226e = new C7459a(null);

    /* renamed from: h.i0.k.f$a */
    /* loaded from: classes2.dex */
    public static final class C7459a {
        private C7459a() {
        }

        public /* synthetic */ C7459a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final C7458f mo25757a() {
            if (mo25758b()) {
                return new C7458f();
            }
            return null;
        }

        /* renamed from: b */
        public final boolean mo25758b() {
            return C7458f.f27225d;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
        if (r1.intValue() >= 9) goto L9;
     */
    static {
        Integer num = null;
        String property = System.getProperty("java.specification.version");
        if (property != null) {
            num = C7094o.m30311i(property);
        }
        boolean z = true;
        if (num == null) {
            try {
                SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]);
            } catch (NoSuchMethodException unused) {
                z = false;
                f27225d = z;
            }
        }
        f27225d = z;
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: e */
    public void mo25729e(SSLSocket sSLSocket, String str, List<EnumC7271b0> list) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        C7234l.m30617e(list, "protocols");
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        List<String> mo25764b = C7462h.f27232c.mo25764b(list);
        C7234l.m30616d(sSLParameters, "sslParameters");
        Object[] array = mo25764b.toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        sSLParameters.setApplicationProtocols((String[]) array);
        sSLSocket.setSSLParameters(sSLParameters);
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: h */
    public String mo25730h(SSLSocket sSLSocket) {
        C7234l.m30617e(sSLSocket, "sslSocket");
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
