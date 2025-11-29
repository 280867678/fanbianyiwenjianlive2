package p451h.p452k0.p461k.p462i;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.net.ssl.SSLSocket;
import p426f.p429c0.C7464p;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.EnumC7641b0;
import p451h.p452k0.p461k.C7822b;
import p451h.p452k0.p461k.C7837h;
import p451h.p452k0.p461k.p462i.C7857j;

/* renamed from: h.k0.k.i.f */
/* loaded from: classes2.dex */
public class C7846f implements AbstractC7859k {

    /* renamed from: a */
    private static final C7857j.AbstractC7858a f30853a;

    /* renamed from: b */
    public static final C7847a f30854b;

    /* renamed from: c */
    private final Method f30855c;

    /* renamed from: d */
    private final Method f30856d;

    /* renamed from: e */
    private final Method f30857e;

    /* renamed from: f */
    private final Method f30858f;

    /* renamed from: g */
    private final Class<? super SSLSocket> f30859g;

    /* renamed from: h.k0.k.i.f$a */
    /* loaded from: classes2.dex */
    public static final class C7847a {

        /* renamed from: h.k0.k.i.f$a$a */
        /* loaded from: classes2.dex */
        public static final class C7848a implements C7857j.AbstractC7858a {

            /* renamed from: a */
            final /* synthetic */ String f30860a;

            C7848a(String str) {
                this.f30860a = str;
            }

            @Override // p451h.p452k0.p461k.p462i.C7857j.AbstractC7858a
            /* renamed from: a */
            public boolean mo981a(SSLSocket sSLSocket) {
                boolean m2274A;
                C7603l.m1980e(sSLSocket, "sslSocket");
                String name = sSLSocket.getClass().getName();
                C7603l.m1981d(name, "sslSocket.javaClass.name");
                m2274A = C7464p.m2274A(name, this.f30860a + '.', false, 2, null);
                return m2274A;
            }

            @Override // p451h.p452k0.p461k.p462i.C7857j.AbstractC7858a
            /* renamed from: b */
            public AbstractC7859k mo980b(SSLSocket sSLSocket) {
                C7603l.m1980e(sSLSocket, "sslSocket");
                return C7846f.f30854b.m992b(sSLSocket.getClass());
            }
        }

        private C7847a() {
        }

        public /* synthetic */ C7847a(C7598g c7598g) {
            this();
        }

        /* renamed from: b */
        public final C7846f m992b(Class<? super SSLSocket> cls) {
            Class<? super SSLSocket> cls2 = cls;
            while (cls2 != null && (!C7603l.m1984a(cls2.getSimpleName(), "OpenSSLSocketImpl"))) {
                cls2 = cls2.getSuperclass();
                if (cls2 == null) {
                    throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
                }
            }
            C7603l.m1982c(cls2);
            return new C7846f(cls2);
        }

        /* renamed from: c */
        public final C7857j.AbstractC7858a m991c(String str) {
            C7603l.m1980e(str, "packageName");
            return new C7848a(str);
        }

        /* renamed from: d */
        public final C7857j.AbstractC7858a m990d() {
            return C7846f.f30853a;
        }
    }

    static {
        C7847a c7847a = new C7847a(null);
        f30854b = c7847a;
        f30853a = c7847a.m991c("com.google.android.gms.org.conscrypt");
    }

    public C7846f(Class<? super SSLSocket> cls) {
        C7603l.m1980e(cls, "sslSocketClass");
        this.f30859g = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        C7603l.m1981d(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f30855c = declaredMethod;
        this.f30856d = cls.getMethod("setHostname", String.class);
        this.f30857e = cls.getMethod("getAlpnSelectedProtocol", new Class[0]);
        this.f30858f = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // p451h.p452k0.p461k.p462i.AbstractC7859k
    /* renamed from: a */
    public boolean mo979a(SSLSocket sSLSocket) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        return this.f30859g.isInstance(sSLSocket);
    }

    @Override // p451h.p452k0.p461k.p462i.AbstractC7859k
    /* renamed from: b */
    public boolean mo978b() {
        return C7822b.f30816e.m1047b();
    }

    @Override // p451h.p452k0.p461k.p462i.AbstractC7859k
    /* renamed from: c */
    public String mo977c(SSLSocket sSLSocket) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        if (!mo979a(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f30857e.invoke(sSLSocket, new Object[0]);
            if (bArr == null) {
                return null;
            }
            Charset charset = StandardCharsets.UTF_8;
            C7603l.m1981d(charset, "StandardCharsets.UTF_8");
            return new String(bArr, charset);
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        } catch (NullPointerException e2) {
            if (!C7603l.m1984a(e2.getMessage(), "ssl == null")) {
                throw e2;
            }
            return null;
        } catch (InvocationTargetException e3) {
            throw new AssertionError(e3);
        }
    }

    @Override // p451h.p452k0.p461k.p462i.AbstractC7859k
    /* renamed from: d */
    public void mo976d(SSLSocket sSLSocket, String str, List<? extends EnumC7641b0> list) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        C7603l.m1980e(list, "protocols");
        if (mo979a(sSLSocket)) {
            try {
                this.f30855c.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.f30856d.invoke(sSLSocket, str);
                }
                this.f30858f.invoke(sSLSocket, C7837h.f30844c.m1012c(list));
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                throw new AssertionError(e2);
            }
        }
    }
}
