package p446h.p447i0.p456k;

import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import p421f.p424c0.C7121o;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.EnumC7298b0;

/* renamed from: h.i0.k.f */
/* loaded from: classes2.dex */
public class C7485f extends C7489h {

    /* renamed from: d */
    private static final boolean f30074d;

    /* renamed from: e */
    public static final C7486a f30075e = new C7486a(null);

    /* renamed from: h.i0.k.f$a */
    /* loaded from: classes2.dex */
    public static final class C7486a {
        private C7486a() {
        }

        public /* synthetic */ C7486a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final C7485f m935a() {
            if (m934b()) {
                return new C7485f();
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m934b() {
            return C7485f.f30074d;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
        if (r1.intValue() >= 9) goto L9;
     */
    static {
        Integer num = null;
        String property = System.getProperty("java.specification.version");
        if (property != null) {
            num = C7121o.m2149i(property);
        }
        boolean z = true;
        if (num == null) {
            try {
                SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]);
            } catch (NoSuchMethodException unused) {
                z = false;
                f30074d = z;
            }
        }
        f30074d = z;
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: e */
    public void mo926e(SSLSocket sSLSocket, String str, List<EnumC7298b0> list) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        C7261l.m1863e(list, "protocols");
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        List<String> m913b = C7489h.f30081c.m913b(list);
        C7261l.m1864d(sSLParameters, "sslParameters");
        Object[] array = m913b.toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        sSLParameters.setApplicationProtocols((String[]) array);
        sSLSocket.setSSLParameters(sSLParameters);
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: h */
    public String mo923h(SSLSocket sSLSocket) {
        C7261l.m1863e(sSLSocket, "sslSocket");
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
